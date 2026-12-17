package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArchiveArrowBack24: ImageVector
    get() {
        if (_ArchiveArrowBack24 != null) {
            return _ArchiveArrowBack24!!
        }
        _ArchiveArrowBack24 = ImageVector.Builder(
            name = "ArchiveArrowBack24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.1f)
                curveToRelative(0.35f, -0.3f, 0.74f, -0.55f, 1.15f, -0.77f)
                curveToRelative(-0.01f, -0.4f, -0.34f, -0.73f, -0.75f, -0.73f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(-2.5f, 8.5f)
                horizontalLineToRelative(3.56f)
                curveToRelative(0.18f, 0.53f, 0.42f, 1.04f, 0.71f, 1.5f)
                horizontalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 4f, 17.25f)
                verticalLineTo(8.62f)
                curveToRelative(-0.6f, -0.4f, -1f, -1.09f, -1f, -1.87f)
                verticalLineToRelative(-1.5f)
                curveTo(3f, 4.01f, 4f, 3f, 5.25f, 3f)
                horizontalLineToRelative(13.5f)
                curveTo(19.99f, 3f, 21f, 4f, 21f, 5.25f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.78f, -0.4f, 1.47f, -1f, 1.87f)
                verticalLineToRelative(2.88f)
                curveToRelative(-0.47f, -0.2f, -0.98f, -0.34f, -1.5f, -0.42f)
                verticalLineTo(9f)
                horizontalLineToRelative(-13f)
                verticalLineToRelative(8.25f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                close()
                moveToRelative(-2.5f, -15f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(5.25f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-6.65f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-0.64f, -0.65f)
                horizontalLineToRelative(2.04f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-2.04f)
                lineToRelative(0.64f, -0.65f)
                close()
            }
        }.build()
        return _ArchiveArrowBack24!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveArrowBack24: ImageVector? = null
