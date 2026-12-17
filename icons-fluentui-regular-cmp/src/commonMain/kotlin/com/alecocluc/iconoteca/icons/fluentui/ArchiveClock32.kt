package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArchiveClock32: ImageVector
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
                moveTo(26f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(2f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, 2.24f)
                verticalLineToRelative(5.28f)
                arcToRelative(8.97f, 8.97f, 0f, false, false, -2f, -1f)
                verticalLineTo(11f)
                horizontalLineTo(6f)
                verticalLineToRelative(12.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 9.5f, 27f)
                horizontalLineToRelative(5.44f)
                curveToRelative(0.36f, 0.73f, 0.82f, 1.4f, 1.35f, 2f)
                horizontalLineTo(9.5f)
                arcTo(5.5f, 5.5f, 0f, false, true, 4f, 23.5f)
                verticalLineTo(10.24f)
                arcTo(3f, 3f, 0f, false, true, 3f, 8f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(20f)
                close()
                moveTo(6f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(20f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF242424)),
            ) {
                moveTo(19f, 14f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, 0.55f)
                curveToRelative(-0.94f, 0.34f, -1.8f, 0.84f, -2.56f, 1.45f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _ArchiveClock32!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveClock32: ImageVector? = null
