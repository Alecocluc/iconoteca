package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Airplane32: ImageVector
    get() {
        if (_Airplane32 != null) {
            return _Airplane32!!
        }
        _Airplane32 = ImageVector.Builder(
            name = "Airplane32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.76f, 2f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, -1.8f, 2f)
                lineTo(14f, 13.56f)
                lineToRelative(-3.8f, 0.17f)
                lineToRelative(-1.46f, -3.4f)
                arcTo(2.2f, 2.2f, 0f, false, false, 6.7f, 9f)
                curveTo(5.77f, 9f, 5f, 9.77f, 5f, 10.71f)
                verticalLineToRelative(3.25f)
                lineTo(3.97f, 14f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                lineToRelative(1.03f, 0.04f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.94f, 0.77f, 1.71f, 1.71f, 1.71f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, 2.02f, -1.33f)
                lineToRelative(1.46f, -3.4f)
                lineToRelative(3.8f, 0.17f)
                lineTo(12.96f, 28f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, 1.8f, 2f)
                curveToRelative(0.94f, 0f, 1.78f, -0.56f, 2.15f, -1.42f)
                lineToRelative(4.22f, -9.83f)
                curveToRelative(1.95f, 0.08f, 3.92f, 0.25f, 5.87f, 0.25f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                curveToRelative(-1.95f, 0f, -3.92f, 0.17f, -5.87f, 0.25f)
                lineTo(16.9f, 3.42f)
                arcTo(2.35f, 2.35f, 0f, false, false, 14.76f, 2f)
                close()
            }
        }.build()
        return _Airplane32!!
    }

@Suppress("ObjectPropertyName")
private var _Airplane32: ImageVector? = null
