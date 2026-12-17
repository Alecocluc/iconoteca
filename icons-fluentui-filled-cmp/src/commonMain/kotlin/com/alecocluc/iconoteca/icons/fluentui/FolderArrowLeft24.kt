package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderArrowLeft24: ImageVector
    get() {
        if (_FolderArrowLeft24 != null) {
            return _FolderArrowLeft24!!
        }
        _FolderArrowLeft24 = ImageVector.Builder(
            name = "FolderArrowLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                verticalLineTo(6.25f)
                curveTo(2f, 4.45f, 3.46f, 3f, 5.25f, 3f)
                horizontalLineToRelative(2.88f)
                curveToRelative(0.6f, 0f, 1.17f, 0.24f, 1.59f, 0.66f)
                lineToRelative(1.53f, 1.53f)
                lineToRelative(-2.6f, 2.59f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.52f, 0.22f)
                horizontalLineTo(2f)
                close()
                moveToRelative(0f, 1.5f)
                verticalLineToRelative(8.25f)
                curveTo(2f, 19.55f, 3.46f, 21f, 5.25f, 21f)
                horizontalLineToRelative(6.77f)
                arcTo(6.5f, 6.5f, 0f, false, true, 22f, 12.81f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-5.69f)
                lineTo(9.72f, 8.84f)
                curveToRelative(-0.42f, 0.42f, -1f, 0.66f, -1.6f, 0.66f)
                horizontalLineTo(2f)
                close()
                moveTo(17.5f, 23f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, 11f)
                close()
                moveToRelative(3f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4.8f)
                lineToRelative(1.65f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(15.71f, 18f)
                horizontalLineToRelative(4.79f)
                close()
            }
        }.build()
        return _FolderArrowLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _FolderArrowLeft24: ImageVector? = null
