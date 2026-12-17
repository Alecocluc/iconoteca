package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CardUiPortraitFlip24: ImageVector
    get() {
        if (_CardUiPortraitFlip24 != null) {
            return _CardUiPortraitFlip24!!
        }
        _CardUiPortraitFlip24 = ImageVector.Builder(
            name = "CardUiPortraitFlip24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 6.75f, 2f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20f, 4.75f)
                verticalLineTo(10f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -1.14f, 3.08f)
                arcTo(12.46f, 12.46f, 0f, false, true, 12f, 14.5f)
                curveToRelative(-2.75f, 0f, -4.74f, -0.67f, -6.1f, -1.42f)
                arcTo(1.75f, 1.75f, 0f, false, false, 4.74f, 10f)
                horizontalLineTo(4f)
                verticalLineTo(4.75f)
                close()
                moveTo(12f, 18f)
                curveToRelative(3.5f, 0f, 6.12f, -0.9f, 8f, -1.97f)
                verticalLineToRelative(3.22f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17.25f, 22f)
                horizontalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4f, 19.25f)
                verticalLineToRelative(-3.22f)
                arcTo(15.84f, 15.84f, 0f, false, false, 12f, 18f)
                close()
                moveTo(8.75f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(8f, 10.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveTo(1.75f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.03f)
                curveToRelative(0.32f, 0.29f, 0.7f, 0.6f, 1.14f, 0.9f)
                curveTo(5.38f, 15.82f, 8.09f, 17f, 12f, 17f)
                curveToRelative(3.91f, 0f, 6.62f, -1.18f, 8.36f, -2.38f)
                curveToRelative(0.44f, -0.3f, 0.82f, -0.61f, 1.14f, -0.9f)
                verticalLineToRelative(1.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.36f)
                curveToRelative(-0.3f, 0.28f, -0.66f, 0.58f, -1.1f, 0.88f)
                curveToRelative(-1.5f, 1.05f, -3.92f, 2.12f, -7.51f, 2.12f)
                reflectiveCurveToRelative(-6f, -1.07f, -7.51f, -2.12f)
                curveToRelative(-0.44f, -0.3f, -0.8f, -0.6f, -1.1f, -0.88f)
                horizontalLineToRelative(1.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _CardUiPortraitFlip24!!
    }

@Suppress("ObjectPropertyName")
private var _CardUiPortraitFlip24: ImageVector? = null
