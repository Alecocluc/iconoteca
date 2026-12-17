package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArchiveClock28: ImageVector
    get() {
        if (_ArchiveClock28 != null) {
            return _ArchiveClock28!!
        }
        _ArchiveClock28 = ImageVector.Builder(
            name = "ArchiveClock28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6.5f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(21f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF242424)),
            ) {
                moveTo(24f, 13.87f)
                arcTo(7.5f, 7.5f, 0f, false, false, 14.5f, 25f)
                horizontalLineTo(8.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 4f, 20.25f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(4.37f)
                close()
                moveTo(11.75f, 12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF242424)),
            ) {
                moveTo(23.5f, 3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-19f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 6.5f)
                verticalLineToRelative(-2f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(19f)
                close()
            }
        }.build()
        return _ArchiveClock28!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveClock28: ImageVector? = null
