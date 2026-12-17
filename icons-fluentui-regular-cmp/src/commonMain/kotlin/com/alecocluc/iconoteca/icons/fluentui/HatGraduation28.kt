package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HatGraduation28: ImageVector
    get() {
        if (_HatGraduation28 != null) {
            return _HatGraduation28!!
        }
        _HatGraduation28 = ImageVector.Builder(
            name = "HatGraduation28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.77f, 3.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 4.46f, 0f)
                lineToRelative(9.91f, 6.11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.02f, 1.27f)
                lineTo(22f, 13.6f)
                verticalLineToRelative(6.65f)
                curveToRelative(0f, 0.3f, -0.16f, 0.48f, -0.35f, 0.67f)
                lineToRelative(-0.41f, 0.37f)
                arcTo(11.37f, 11.37f, 0f, false, true, 14f, 24f)
                arcToRelative(11.05f, 11.05f, 0f, false, true, -7.65f, -3.08f)
                curveToRelative(-0.19f, -0.2f, -0.35f, -0.37f, -0.35f, -0.67f)
                verticalLineTo(13.6f)
                lineToRelative(-3f, -1.96f)
                verticalLineToRelative(6.11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(10.5f)
                lineToRelative(0.01f, -0.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.35f, -0.76f)
                lineToRelative(9.9f, -6.11f)
                close()
                moveTo(7.5f, 14.58f)
                verticalLineToRelative(5.36f)
                arcTo(9.86f, 9.86f, 0f, false, false, 14f, 22.5f)
                arcToRelative(9.56f, 9.56f, 0f, false, false, 6.5f, -2.56f)
                verticalLineToRelative(-5.36f)
                lineToRelative(-4.17f, 2.73f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -4.66f, 0f)
                lineTo(7.5f, 14.58f)
                close()
                moveToRelative(7.94f, -9.8f)
                curveToRelative(-0.88f, -0.55f, -2f, -0.55f, -2.88f, 0f)
                lineToRelative(-8.91f, 5.49f)
                lineToRelative(8.84f, 5.78f)
                curveToRelative(0.92f, 0.6f, 2.1f, 0.6f, 3.02f, 0f)
                lineToRelative(8.84f, -5.78f)
                lineToRelative(-8.9f, -5.5f)
                close()
            }
        }.build()
        return _HatGraduation28!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduation28: ImageVector? = null
