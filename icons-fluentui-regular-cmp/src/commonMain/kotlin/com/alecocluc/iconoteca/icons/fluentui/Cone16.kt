package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cone16: ImageVector
    get() {
        if (_Cone16 != null) {
            return _Cone16!!
        }
        _Cone16 = ImageVector.Builder(
            name = "Cone16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 15f)
                curveToRelative(-2.23f, 0f, -6f, -0.42f, -6f, -2f)
                lineToRelative(0.01f, -0.12f)
                lineToRelative(0.05f, -0.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.04f, -0.1f)
                lineToRelative(5.45f, -11.3f)
                arcToRelative(0.52f, 0.52f, 0f, false, true, 0.9f, 0f)
                lineToRelative(5.45f, 11.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.04f, 0.1f)
                lineToRelative(0.05f, 0.2f)
                lineToRelative(0.01f, 0.12f)
                curveToRelative(0f, 1.58f, -3.77f, 2f, -6f, 2f)
                close()
                moveToRelative(-4.99f, -1.98f)
                curveToRelative(0.2f, 0.34f, 2.03f, 0.98f, 4.99f, 0.98f)
                curveToRelative(2.94f, 0f, 4.76f, -0.63f, 4.99f, -1f)
                lineToRelative(-0.01f, -0.03f)
                lineTo(8f, 2.65f)
                lineTo(3.01f, 13.02f)
                close()
            }
        }.build()
        return _Cone16!!
    }

@Suppress("ObjectPropertyName")
private var _Cone16: ImageVector? = null
