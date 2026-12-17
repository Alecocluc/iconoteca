package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArchiveMultiple24: ImageVector
    get() {
        if (_ArchiveMultiple24 != null) {
            return _ArchiveMultiple24!!
        }
        _ArchiveMultiple24 = ImageVector.Builder(
            name = "ArchiveMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 2f)
                curveTo(3.78f, 2f, 3f, 2.78f, 3f, 3.75f)
                verticalLineToRelative(1.5f)
                curveTo(3f, 6.22f, 3.78f, 7f, 4.75f, 7f)
                horizontalLineToRelative(13.5f)
                curveTo(19.22f, 7f, 20f, 6.22f, 20f, 5.25f)
                verticalLineToRelative(-1.5f)
                curveTo(20f, 2.78f, 19.22f, 2f, 18.25f, 2f)
                horizontalLineTo(4.75f)
                close()
                moveTo(19f, 8f)
                horizontalLineTo(4f)
                verticalLineToRelative(7.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(7.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 19f, 15.75f)
                verticalLineTo(8f)
                close()
                moveTo(9f, 11.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(12.5f, 0.5f)
                curveToRelative(0f, -1.23f, -0.59f, -2.32f, -1.5f, -3f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 2.35f, -1.9f, 4.25f, -4.25f, 4.25f)
                horizontalLineToRelative(-8.5f)
                curveToRelative(0.68f, 0.91f, 1.77f, 1.5f, 3f, 1.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, 5.75f, -5.75f)
                verticalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _ArchiveMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveMultiple24: ImageVector? = null
