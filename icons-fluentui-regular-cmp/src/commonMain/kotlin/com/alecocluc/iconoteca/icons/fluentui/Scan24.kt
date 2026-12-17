package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Scan24: ImageVector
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
                moveToRelative(3.25f, 12.33f)
                lineToRelative(-0.04f, 0.07f)
                lineToRelative(-0.06f, 0.1f)
                lineToRelative(-4.76f, 5.85f)
                arcToRelative(8.54f, 8.54f, 0f, false, false, 7.26f, -2f)
                lineToRelative(-2.08f, -4.54f)
                curveToRelative(-0.1f, 0.18f, -0.2f, 0.36f, -0.32f, 0.52f)
                close()
                moveTo(4.49f, 16f)
                arcToRelative(8.53f, 8.53f, 0f, false, false, 4.34f, 3.9f)
                lineTo(11.99f, 16f)
                horizontalLineToRelative(-0.19f)
                lineToRelative(-0.13f, -0.01f)
                horizontalLineTo(4.49f)
                close()
                moveTo(20.13f, 9.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(4.02f, 4.02f, 0f, false, true, 0.3f, 0.41f)
                lineToRelative(0.05f, 0.1f)
                lineToRelative(0.04f, 0.07f)
                curveToRelative(0.08f, 0.16f, 0.16f, 0.33f, 0.22f, 0.5f)
                lineToRelative(3.02f, 6.57f)
                arcToRelative(8.46f, 8.46f, 0f, false, false, 1.37f, -7.65f)
                close()
                moveTo(3.5f, 12f)
                curveToRelative(0f, 0.86f, 0.13f, 1.7f, 0.37f, 2.49f)
                horizontalLineToRelative(5f)
                arcToRelative(4f, 4f, 0f, false, true, -0.23f, -0.32f)
                lineToRelative(-0.14f, -0.23f)
                lineToRelative(-3.61f, -6.6f)
                arcTo(8.46f, 8.46f, 0f, false, false, 3.5f, 12f)
                close()
                moveToRelative(6.52f, -1.53f)
                lineToRelative(-0.04f, 0.08f)
                arcTo(2.48f, 2.48f, 0f, false, false, 9.5f, 12f)
                curveToRelative(0f, 1.3f, 0.98f, 2.36f, 2.24f, 2.49f)
                horizontalLineToRelative(0.52f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.03f, -4.98f)
                horizontalLineToRelative(-0.43f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.78f, 0.96f)
                close()
                moveTo(12f, 3.5f)
                curveToRelative(-2.4f, 0f, -4.55f, 0.99f, -6.1f, 2.58f)
                lineToRelative(2.4f, 4.38f)
                arcToRelative(4f, 4f, 0f, false, true, 0.49f, -0.85f)
                lineToRelative(3.9f, -6.08f)
                arcTo(8.62f, 8.62f, 0f, false, false, 12f, 3.5f)
                close()
                moveToRelative(-0.4f, 4.52f)
                arcToRelative(4.05f, 4.05f, 0f, false, true, 0.7f, 0f)
                horizontalLineToRelative(7.2f)
                arcTo(8.52f, 8.52f, 0f, false, false, 14.6f, 3.9f)
                lineToRelative(-0.3f, -0.09f)
                lineToRelative(-2.7f, 4.21f)
                close()
            }
        }.build()
        return _Scan24!!
    }

@Suppress("ObjectPropertyName")
private var _Scan24: ImageVector? = null
