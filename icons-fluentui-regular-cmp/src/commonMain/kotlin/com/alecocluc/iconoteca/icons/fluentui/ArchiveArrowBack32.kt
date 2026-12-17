package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArchiveArrowBack32: ImageVector
    get() {
        if (_ArchiveArrowBack32 != null) {
            return _ArchiveArrowBack32!!
        }
        _ArchiveArrowBack32 = ImageVector.Builder(
            name = "ArchiveArrowBack32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 14f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4.34f)
                arcToRelative(8.99f, 8.99f, 0f, false, true, 2.55f, -1.45f)
                arcTo(1f, 1f, 0f, false, false, 19f, 14f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(9.5f, 27f)
                horizontalLineToRelative(5.44f)
                curveToRelative(0.36f, 0.73f, 0.81f, 1.4f, 1.35f, 2f)
                horizontalLineTo(9.5f)
                arcTo(5.5f, 5.5f, 0f, false, true, 4f, 23.5f)
                verticalLineTo(10.24f)
                arcTo(3f, 3f, 0f, false, true, 3f, 8f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(20f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(2f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, 2.24f)
                verticalLineToRelative(5.28f)
                arcToRelative(8.97f, 8.97f, 0f, false, false, -2f, -1f)
                verticalLineTo(11f)
                horizontalLineTo(6f)
                verticalLineToRelative(12.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 9.5f, 27f)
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
                moveToRelative(17f, 25.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                close()
                moveToRelative(-1.22f, -10.22f)
                lineToRelative(-1.22f, 1.22f)
                horizontalLineToRelative(2.69f)
                curveToRelative(2.35f, 0f, 4.25f, 1.9f, 4.25f, 4.25f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 23.25f, 23f)
                horizontalLineToRelative(-2.69f)
                lineToRelative(1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                close()
            }
        }.build()
        return _ArchiveArrowBack32!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveArrowBack32: ImageVector? = null
