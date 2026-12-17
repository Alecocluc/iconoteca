package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArchiveArrowBack28: ImageVector
    get() {
        if (_ArchiveArrowBack28 != null) {
            return _ArchiveArrowBack28!!
        }
        _ArchiveArrowBack28 = ImageVector.Builder(
            name = "ArchiveArrowBack28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(19f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-19f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 6.5f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(1f, 5f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(4.37f)
                arcTo(7.5f, 7.5f, 0f, false, false, 14.5f, 25f)
                horizontalLineTo(8.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 4f, 20.25f)
                verticalLineTo(9.5f)
                close()
                moveToRelative(7.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveToRelative(15.25f, 8f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-8.15f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(17.71f, 20f)
                horizontalLineToRelative(2.54f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23f, 22.75f)
                verticalLineTo(23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 20.25f, 19f)
                horizontalLineToRelative(-2.54f)
                lineToRelative(1.14f, -1.15f)
                close()
            }
        }.build()
        return _ArchiveArrowBack28!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveArrowBack28: ImageVector? = null
