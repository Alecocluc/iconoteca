package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageShadow24: ImageVector
    get() {
        if (_ImageShadow24 != null) {
            return _ImageShadow24!!
        }
        _ImageShadow24 = ImageVector.Builder(
            name = "ImageShadow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 6.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(2f, 5.25f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                horizontalLineToRelative(9f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-9f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 14.25f)
                verticalLineToRelative(-9f)
                close()
                moveTo(5.25f, 3.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.23f, 0.04f, 0.45f, 0.13f, 0.65f)
                lineToRelative(4.58f, -4.29f)
                curveToRelative(0.87f, -0.8f, 2.21f, -0.8f, 3.08f, 0f)
                lineToRelative(4.58f, 4.3f)
                curveToRelative(0.09f, -0.2f, 0.13f, -0.43f, 0.13f, -0.66f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(9.52f, 12.42f)
                lineToRelative(-4.5f, -4.21f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.03f, 0f)
                lineToRelative(-4.5f, 4.21f)
                curveToRelative(0.16f, 0.05f, 0.33f, 0.08f, 0.51f, 0.08f)
                horizontalLineToRelative(9f)
                curveToRelative(0.18f, 0f, 0.35f, -0.03f, 0.52f, -0.08f)
                close()
                moveTo(6.5f, 18.75f)
                verticalLineToRelative(-0.25f)
                horizontalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(0.25f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 2.9f, -2.35f, 5.25f, -5.25f, 5.25f)
                horizontalLineToRelative(-7f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.25f, -3.25f)
                close()
            }
        }.build()
        return _ImageShadow24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageShadow24: ImageVector? = null
