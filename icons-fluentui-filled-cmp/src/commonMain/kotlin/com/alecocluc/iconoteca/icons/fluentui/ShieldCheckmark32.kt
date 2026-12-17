package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldCheckmark32: ImageVector
    get() {
        if (_ShieldCheckmark32 != null) {
            return _ShieldCheckmark32!!
        }
        _ShieldCheckmark32 = ImageVector.Builder(
            name = "ShieldCheckmark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.55f, 2.17f)
                arcToRelative(1f, 1f, 0f, false, false, -1.1f, 0f)
                arcTo(25.23f, 25.23f, 0f, false, true, 3.9f, 6.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, 1f)
                verticalLineTo(16f)
                curveToRelative(0f, 3.88f, 2.12f, 7.17f, 4.7f, 9.55f)
                curveToRelative(2.57f, 2.37f, 5.74f, 3.97f, 8.12f, 4.41f)
                lineTo(16f, 30f)
                lineToRelative(0.18f, -0.04f)
                curveToRelative(0.28f, -0.05f, 0.58f, -0.12f, 0.88f, -0.2f)
                arcTo(9f, 9f, 0f, true, true, 29f, 16.29f)
                verticalLineTo(7.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, -1f)
                arcToRelative(25.23f, 25.23f, 0f, false, true, -11.55f, -4.33f)
                close()
                moveTo(23f, 15.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(4.53f, 4.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-4.72f, 4.72f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(5.25f, -5.25f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                close()
            }
        }.build()
        return _ShieldCheckmark32!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldCheckmark32: ImageVector? = null
