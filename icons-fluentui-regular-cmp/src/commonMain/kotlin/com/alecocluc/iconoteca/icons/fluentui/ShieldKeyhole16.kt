package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldKeyhole16: ImageVector
    get() {
        if (_ShieldKeyhole16 != null) {
            return _ShieldKeyhole16!!
        }
        _ShieldKeyhole16 = ImageVector.Builder(
            name = "ShieldKeyhole16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.25f, 7.25f)
                curveToRelative(0f, 0.51f, -0.3f, 0.95f, -0.75f, 1.15f)
                verticalLineToRelative(1.1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(8.4f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.75f, -1.15f)
                close()
                moveToRelative(-2.1f, -5.2f)
                arcTo(9.27f, 9.27f, 0f, false, true, 2.55f, 3.5f)
                lineToRelative(-0.06f, -0.01f)
                arcTo(0.5f, 0.5f, 0f, false, false, 2f, 4f)
                verticalLineToRelative(2.76f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 3.69f, 6.45f)
                lineToRelative(2.06f, 1.22f)
                curveToRelative(0.15f, 0.1f, 0.35f, 0.1f, 0.5f, 0f)
                lineToRelative(2.07f, -1.22f)
                arcTo(7.5f, 7.5f, 0f, false, false, 14f, 6.76f)
                verticalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-0.06f)
                arcToRelative(4.96f, 4.96f, 0f, false, true, -0.8f, -0.06f)
                arcToRelative(8.98f, 8.98f, 0f, false, true, -4.29f, -1.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-0.11f, 0.1f)
                curveToRelative(-0.09f, 0.08f, -0.22f, 0.18f, -0.4f, 0.3f)
                close()
                moveTo(3f, 6.74f)
                verticalLineTo(4.49f)
                arcToRelative(9.6f, 9.6f, 0f, false, false, 2.78f, -0.63f)
                arcTo(9.3f, 9.3f, 0f, false, false, 8f, 2.65f)
                lineToRelative(0.3f, 0.22f)
                arcToRelative(9.69f, 9.69f, 0f, false, false, 4.7f, 1.6f)
                verticalLineToRelative(2.29f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -3.2f, 5.6f)
                lineTo(8f, 13.41f)
                lineToRelative(-1.8f, -1.07f)
                arcTo(6.5f, 6.5f, 0f, false, true, 3f, 6.75f)
                close()
            }
        }.build()
        return _ShieldKeyhole16!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldKeyhole16: ImageVector? = null
