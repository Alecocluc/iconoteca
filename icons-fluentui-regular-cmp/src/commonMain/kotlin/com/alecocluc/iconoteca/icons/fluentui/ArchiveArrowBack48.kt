package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArchiveArrowBack48: ImageVector
    get() {
        if (_ArchiveArrowBack48 != null) {
            return _ArchiveArrowBack48!!
        }
        _ArchiveArrowBack48 = ImageVector.Builder(
            name = "ArchiveArrowBack48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35f, 24f)
                arcToRelative(11f, 11f, 0f, true, true, 0f, 22f)
                arcToRelative(11f, 11f, 0f, false, true, 0f, -22f)
                close()
                moveToRelative(2.75f, -18f)
                curveTo(40.1f, 6f, 42f, 7.9f, 42f, 10.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 1.52f, -0.8f, 2.85f, -2f, 3.6f)
                verticalLineTo(23f)
                arcToRelative(12.9f, 12.9f, 0f, false, false, -2.5f, -0.76f)
                verticalLineTo(18f)
                horizontalLineToRelative(-27f)
                verticalLineToRelative(17.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(8.55f)
                curveToRelative(0.33f, 0.88f, 0.74f, 1.72f, 1.24f, 2.5f)
                horizontalLineToRelative(-9.79f)
                arcTo(6.25f, 6.25f, 0f, false, true, 8f, 35.75f)
                verticalLineToRelative(-18.4f)
                curveToRelative(-1.2f, -0.75f, -2f, -2.08f, -2f, -3.6f)
                verticalLineToRelative(-3.5f)
                curveTo(6f, 7.9f, 7.9f, 6f, 10.25f, 6f)
                horizontalLineToRelative(27.5f)
                close()
                moveToRelative(-6.04f, 24.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, -1.4f)
                lineTo(30.4f, 35f)
                horizontalLineTo(36f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineToRelative(-5.59f)
                lineToRelative(1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                close()
                moveTo(27.75f, 22f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.23f, 1.48f)
                arcToRelative(13f, 13f, 0f, false, false, -1.64f, 1.02f)
                horizontalLineToRelative(-7.09f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(7.5f)
                close()
                moveTo(10.25f, 8.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(27.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-27.5f)
                close()
            }
        }.build()
        return _ArchiveArrowBack48!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveArrowBack48: ImageVector? = null
