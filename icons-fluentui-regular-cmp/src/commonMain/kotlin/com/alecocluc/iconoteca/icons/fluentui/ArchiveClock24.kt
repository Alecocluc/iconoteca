package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArchiveClock24: ImageVector
    get() {
        if (_ArchiveClock24 != null) {
            return _ArchiveClock24!!
        }
        _ArchiveClock24 = ImageVector.Builder(
            name = "ArchiveClock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(17.5f, 14f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF242424)),
            ) {
                moveTo(18.75f, 3f)
                curveTo(19.99f, 3f, 21f, 4f, 21f, 5.25f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.78f, -0.4f, 1.47f, -1f, 1.87f)
                verticalLineToRelative(2.88f)
                curveToRelative(-0.47f, -0.2f, -0.98f, -0.34f, -1.5f, -0.42f)
                verticalLineTo(9f)
                horizontalLineToRelative(-13f)
                verticalLineToRelative(8.25f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(3.56f)
                curveToRelative(0.18f, 0.53f, 0.42f, 1.04f, 0.71f, 1.5f)
                horizontalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 4f, 17.25f)
                verticalLineTo(8.62f)
                curveToRelative(-0.6f, -0.4f, -1f, -1.09f, -1f, -1.87f)
                verticalLineToRelative(-1.5f)
                curveTo(3f, 4.01f, 4f, 3f, 5.25f, 3f)
                horizontalLineToRelative(13.5f)
                close()
                moveTo(5.25f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(5.25f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF242424)),
            ) {
                moveTo(13.75f, 11f)
                curveToRelative(0.4f, 0f, 0.74f, 0.33f, 0.75f, 0.73f)
                curveToRelative(-0.41f, 0.22f, -0.8f, 0.48f, -1.15f, 0.77f)
                horizontalLineToRelative(-3.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.5f)
                close()
            }
        }.build()
        return _ArchiveClock24!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveClock24: ImageVector? = null
