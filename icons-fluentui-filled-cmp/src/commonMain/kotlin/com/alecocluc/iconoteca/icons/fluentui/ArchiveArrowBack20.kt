package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArchiveArrowBack20: ImageVector
    get() {
        if (_ArchiveArrowBack20 != null) {
            return _ArchiveArrowBack20!!
        }
        _ArchiveArrowBack20 = ImageVector.Builder(
            name = "ArchiveArrowBack20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.25f)
                curveTo(2f, 3.56f, 2.56f, 3f, 3.25f, 3f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(1.5f)
                curveTo(18f, 6.44f, 17.44f, 7f, 16.75f, 7f)
                horizontalLineTo(3.25f)
                curveTo(2.56f, 7f, 2f, 6.44f, 2f, 5.75f)
                verticalLineToRelative(-1.5f)
                close()
                moveTo(3f, 8f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(1.6f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -5.66f, 0.4f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.76f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -0.66f, 6f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(8f)
                close()
                moveToRelative(11.5f, 11f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(-0.9f, -6.4f)
                lineToRelative(-0.9f, 0.9f)
                horizontalLineToRelative(1.55f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17f, 16.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-1.54f)
                lineToRelative(0.9f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.7f)
                lineToRelative(-1.76f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.76f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _ArchiveArrowBack20!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveArrowBack20: ImageVector? = null
