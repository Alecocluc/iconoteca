package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArchiveArrowBack28: ImageVector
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
                moveTo(11.75f, 12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(3f, 5.25f)
                curveTo(3f, 4.01f, 4f, 3f, 5.25f, 3f)
                horizontalLineToRelative(17.5f)
                curveTo(23.99f, 3f, 25f, 4f, 25f, 5.25f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.78f, -0.4f, 1.47f, -1f, 1.87f)
                verticalLineToRelative(4.75f)
                arcToRelative(7.45f, 7.45f, 0f, false, false, -1.5f, -0.6f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-17f)
                verticalLineToRelative(10.75f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(4.87f)
                curveToRelative(0.24f, 0.54f, 0.53f, 1.04f, 0.88f, 1.5f)
                horizontalLineTo(8.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 4f, 20.25f)
                verticalLineTo(9.12f)
                curveToRelative(-0.6f, -0.4f, -1f, -1.09f, -1f, -1.87f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(2.25f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(17.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(5.25f)
                close()
                moveTo(27f, 20.5f)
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
