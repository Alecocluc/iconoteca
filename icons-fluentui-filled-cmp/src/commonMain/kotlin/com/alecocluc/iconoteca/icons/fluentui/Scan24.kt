package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Scan24: ImageVector
    get() {
        if (_Scan24 != null) {
            return _Scan24!!
        }
        _Scan24 = ImageVector.Builder(
            name = "Scan24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(3.33f, 12.22f)
                arcToRelative(4f, 4f, 0f, false, true, -0.26f, 0.34f)
                lineToRelative(-0.14f, 0.17f)
                lineToRelative(-3.95f, 5.2f)
                arcToRelative(8.07f, 8.07f, 0f, false, false, 6.24f, -1.87f)
                lineToRelative(-1.9f, -3.84f)
                close()
                moveToRelative(-3.9f, 1.8f)
                horizontalLineTo(5.09f)
                arcToRelative(8.03f, 8.03f, 0f, false, false, 3.82f, 3.36f)
                lineToRelative(2.54f, -3.36f)
                close()
                moveToRelative(8.32f, -6.03f)
                horizontalLineToRelative(-4.28f)
                lineToRelative(0.06f, 0.13f)
                lineToRelative(0.12f, 0.23f)
                lineToRelative(3f, 6.09f)
                arcToRelative(7.96f, 7.96f, 0f, false, false, 1.1f, -6.45f)
                close()
                moveTo(5.05f, 8.05f)
                arcToRelative(7.96f, 7.96f, 0f, false, false, -0.8f, 5.97f)
                horizontalLineToRelative(4.29f)
                lineToRelative(-0.06f, -0.09f)
                lineToRelative(-3.44f, -5.88f)
                close()
                moveTo(12f, 10f)
                arcToRelative(2f, 2f, 0f, false, false, -1.58f, 0.77f)
                lineToRelative(-0.1f, 0.17f)
                arcToRelative(1f, 1f, 0f, false, true, -0.09f, 0.12f)
                arcToRelative(2f, 2f, 0f, false, false, 3.17f, 2.36f)
                lineToRelative(0.16f, -0.2f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, -0.13f)
                arcTo(2f, 2f, 0f, false, false, 12f, 10f)
                close()
                moveToRelative(0f, -6f)
                curveToRelative(-2.2f, 0f, -4.2f, 0.9f, -5.65f, 2.33f)
                lineToRelative(2.17f, 3.7f)
                arcToRelative(4f, 4f, 0f, false, true, 0.25f, -0.39f)
                lineTo(12.15f, 4f)
                horizontalLineTo(12f)
                close()
                moveToRelative(2.28f, 0.33f)
                lineTo(12.1f, 8f)
                horizontalLineToRelative(6.83f)
                arcToRelative(8.02f, 8.02f, 0f, false, false, -4.64f, -3.66f)
                close()
            }
        }.build()
        return _Scan24!!
    }

@Suppress("ObjectPropertyName")
private var _Scan24: ImageVector? = null
