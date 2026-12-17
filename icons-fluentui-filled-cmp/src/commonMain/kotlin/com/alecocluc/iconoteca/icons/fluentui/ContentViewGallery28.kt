package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ContentViewGallery28: ImageVector
    get() {
        if (_ContentViewGallery28 != null) {
            return _ContentViewGallery28!!
        }
        _ContentViewGallery28 = ImageVector.Builder(
            name = "ContentViewGallery28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                horizontalLineTo(17f)
                verticalLineToRelative(22f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                close()
                moveTo(18.5f, 17f)
                verticalLineToRelative(-6f)
                horizontalLineTo(25f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6.5f)
                close()
                moveToRelative(0f, 8f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(25f)
                verticalLineToRelative(2.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(18.5f)
                close()
                moveToRelative(0f, -22f)
                verticalLineToRelative(6.5f)
                horizontalLineTo(25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(18.5f)
                close()
                moveTo(7.75f, 7.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(8f, 12f)
                verticalLineTo(9f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(3f)
                horizontalLineTo(8f)
                close()
                moveToRelative(-1.5f, 4.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveTo(7.25f, 19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _ContentViewGallery28!!
    }

@Suppress("ObjectPropertyName")
private var _ContentViewGallery28: ImageVector? = null
