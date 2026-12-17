package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArchiveArrowBack48: ImageVector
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
                moveTo(8f, 17.4f)
                curveToRelative(0.32f, 0.06f, 0.66f, 0.1f, 1f, 0.1f)
                horizontalLineToRelative(30f)
                curveToRelative(0.34f, 0f, 0.68f, -0.04f, 1f, -0.1f)
                verticalLineTo(23f)
                arcToRelative(12.96f, 12.96f, 0f, false, false, -11.02f, 0.48f)
                lineToRelative(0.02f, -0.23f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(7.09f)
                arcToRelative(12.98f, 12.98f, 0f, false, false, -3.3f, 17.5f)
                horizontalLineToRelative(-9.79f)
                arcTo(6.25f, 6.25f, 0f, false, true, 8f, 35.75f)
                verticalLineTo(17.4f)
                close()
                moveToRelative(23.7f, 12.9f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, -1.4f)
                lineTo(30.42f, 35f)
                horizontalLineTo(36f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineToRelative(-5.59f)
                lineToRelative(1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                close()
                moveTo(39f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3.5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(30f)
                close()
            }
        }.build()
        return _ArchiveArrowBack48!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveArrowBack48: ImageVector? = null
