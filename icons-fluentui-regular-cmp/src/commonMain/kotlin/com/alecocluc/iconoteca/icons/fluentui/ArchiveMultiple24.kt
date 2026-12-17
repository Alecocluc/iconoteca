package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArchiveMultiple24: ImageVector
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
                moveTo(9.75f, 10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.75f)
                close()
                moveToRelative(-5f, -8.5f)
                curveTo(3.78f, 2f, 3f, 2.78f, 3f, 3.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.7f, 0.4f, 1.3f, 1f, 1.58f)
                verticalLineToRelative(7.92f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(7.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 19f, 15.75f)
                verticalLineTo(7.83f)
                curveToRelative(0.6f, -0.28f, 1f, -0.88f, 1f, -1.58f)
                verticalLineToRelative(-2.5f)
                curveTo(20f, 2.78f, 19.22f, 2f, 18.25f, 2f)
                horizontalLineTo(4.75f)
                close()
                moveToRelative(0.75f, 13.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(7.75f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                close()
                moveToRelative(-1f, -12f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineTo(4.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineToRelative(-2.5f)
                close()
                moveToRelative(17f, 8f)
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
