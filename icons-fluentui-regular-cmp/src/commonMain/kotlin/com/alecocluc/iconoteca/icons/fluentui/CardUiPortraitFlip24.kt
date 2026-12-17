package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CardUiPortraitFlip24: ImageVector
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
                curveToRelative(-0.27f, 0f, -0.52f, 0.06f, -0.75f, 0.17f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(6.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(5.42f)
                curveToRelative(-0.23f, -0.11f, -0.48f, -0.17f, -0.75f, -0.17f)
                horizontalLineTo(4f)
                verticalLineTo(4.75f)
                close()
                moveToRelative(14.5f, 12.02f)
                curveToRelative(0.55f, -0.23f, 1.04f, -0.48f, 1.5f, -0.74f)
                verticalLineToRelative(3.22f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17.25f, 22f)
                horizontalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4f, 19.25f)
                verticalLineToRelative(-3.22f)
                curveToRelative(0.46f, 0.26f, 0.95f, 0.5f, 1.5f, 0.74f)
                verticalLineToRelative(2.48f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-2.48f)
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
                moveTo(8f, 6.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-6.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 6.75f)
                close()
                moveTo(8.75f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _CardUiPortraitFlip24!!
    }

@Suppress("ObjectPropertyName")
private var _CardUiPortraitFlip24: ImageVector? = null
