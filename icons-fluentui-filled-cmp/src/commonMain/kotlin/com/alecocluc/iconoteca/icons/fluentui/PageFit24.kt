package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PageFit24: ImageVector
    get() {
        if (_PageFit24 != null) {
            return _PageFit24!!
        }
        _PageFit24 = ImageVector.Builder(
            name = "PageFit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.25f, 4f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22f, 7.75f)
                verticalLineToRelative(8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 18.25f, 20f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 16.25f)
                verticalLineToRelative(-8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 4f)
                horizontalLineToRelative(12.5f)
                close()
                moveToRelative(0f, 9f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.28f, -0.74f, 0.65f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineTo(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.41f, 0.5f)
                horizontalLineToRelative(-1.34f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, 1.5f)
                horizontalLineTo(17f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -1.85f)
                verticalLineToRelative(-1.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(-12.5f, 0f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.28f, -0.74f, 0.65f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, false, 1.85f, 2f)
                horizontalLineToRelative(1.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, -1.5f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.41f)
                verticalLineToRelative(-1.34f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(2.5f, -6f)
                horizontalLineToRelative(-1.4f)
                arcToRelative(2f, 2f, 0f, false, false, -1.84f, 1.84f)
                lineTo(5f, 9f)
                verticalLineToRelative(1.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(8.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.41f, -0.4f)
                lineTo(7f, 8.5f)
                horizontalLineToRelative(1.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.1f)
                close()
                moveTo(17f, 7f)
                horizontalLineToRelative(-1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, 1.5f)
                horizontalLineTo(17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineToRelative(1.34f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0.1f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, false, -1.85f, -2f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _PageFit24!!
    }

@Suppress("ObjectPropertyName")
private var _PageFit24: ImageVector? = null
