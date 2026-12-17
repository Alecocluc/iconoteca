package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArchiveClock32: ImageVector
    get() {
        if (_ArchiveClock32 != null) {
            return _ArchiveClock32!!
        }
        _ArchiveClock32 = ImageVector.Builder(
            name = "ArchiveClock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 30.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, 15f)
                close()
                moveTo(22.75f, 18f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(23.5f)
                verticalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF242424)),
            ) {
                moveTo(28f, 15.52f)
                arcToRelative(8.96f, 8.96f, 0f, false, false, -8.1f, -0.97f)
                arcTo(1f, 1f, 0f, false, false, 19f, 14f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4.34f)
                arcToRelative(8.98f, 8.98f, 0f, false, false, -1.05f, 13f)
                horizontalLineTo(9.5f)
                arcTo(5.5f, 5.5f, 0f, false, true, 4f, 23.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(4.52f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF242424)),
            ) {
                moveTo(27f, 3f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(22f)
                close()
            }
        }.build()
        return _ArchiveClock32!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveClock32: ImageVector? = null
