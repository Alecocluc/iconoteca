package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArchiveClock20: ImageVector
    get() {
        if (_ArchiveClock20 != null) {
            return _ArchiveClock20!!
        }
        _ArchiveClock20 = ImageVector.Builder(
            name = "ArchiveClock20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(14.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF242424)),
            ) {
                moveTo(17f, 9.6f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -5.66f, 0.4f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.76f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -0.66f, 6f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(8f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(1.6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF242424)),
            ) {
                moveTo(16.75f, 3f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(1.5f)
                curveTo(18f, 6.44f, 17.44f, 7f, 16.75f, 7f)
                horizontalLineTo(3.25f)
                curveTo(2.56f, 7f, 2f, 6.44f, 2f, 5.75f)
                verticalLineToRelative(-1.5f)
                curveTo(2f, 3.56f, 2.56f, 3f, 3.25f, 3f)
                horizontalLineToRelative(13.5f)
                close()
            }
        }.build()
        return _ArchiveClock20!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveClock20: ImageVector? = null
