package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideRecord48: ImageVector
    get() {
        if (_SlideRecord48 != null) {
            return _SlideRecord48!!
        }
        _SlideRecord48 = ImageVector.Builder(
            name = "SlideRecord48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 8f)
                arcTo(4.75f, 4.75f, 0f, false, false, 4f, 12.75f)
                verticalLineToRelative(22.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 8.75f, 40f)
                horizontalLineTo(23f)
                arcToRelative(12.96f, 12.96f, 0f, false, true, -0.52f, -8.5f)
                horizontalLineToRelative(-9.23f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(10.21f)
                curveToRelative(0.8f, -1.54f, 1.9f, -2.9f, 3.23f, -4f)
                horizontalLineTo(13.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(17.5f)
                curveToRelative(0.15f, 0f, 0.29f, 0.03f, 0.42f, 0.07f)
                arcTo(13f, 13f, 0f, false, true, 44f, 25.62f)
                verticalLineTo(12.75f)
                arcTo(4.75f, 4.75f, 0f, false, false, 39.25f, 8f)
                horizontalLineTo(8.75f)
                close()
                moveTo(12f, 17.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(35f, 43.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 0f, -17f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 0f, 17f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(11f, 11f, 0f, true, false, 0f, -22f)
                arcToRelative(11f, 11f, 0f, false, false, 0f, 22f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
            }
        }.build()
        return _SlideRecord48!!
    }

@Suppress("ObjectPropertyName")
private var _SlideRecord48: ImageVector? = null
