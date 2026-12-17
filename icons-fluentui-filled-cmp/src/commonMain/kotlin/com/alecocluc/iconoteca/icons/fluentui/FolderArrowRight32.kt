package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderArrowRight32: ImageVector
    get() {
        if (_FolderArrowRight32 != null) {
            return _FolderArrowRight32!!
        }
        _FolderArrowRight32 = ImageVector.Builder(
            name = "FolderArrowRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(3.96f)
                curveToRelative(0.93f, 0f, 1.82f, 0.37f, 2.48f, 1.03f)
                lineTo(15f, 7.09f)
                lineToRelative(-3.47f, 3.47f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.07f, 0.44f)
                horizontalLineTo(2f)
                verticalLineTo(8.5f)
                close()
                moveTo(2f, 13f)
                verticalLineToRelative(10.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 28f)
                horizontalLineToRelative(10.02f)
                arcTo(9f, 9f, 0f, false, true, 30f, 16.3f)
                verticalLineTo(12f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, -4.5f)
                horizontalLineToRelative(-8.09f)
                lineToRelative(-4.47f, 4.47f)
                arcTo(3.5f, 3.5f, 0f, false, true, 10.46f, 13f)
                horizontalLineTo(2f)
                close()
                moveToRelative(29.5f, 10f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 15f, 0f)
                close()
                moveToRelative(-12.25f, -1f)
                horizontalLineToRelative(7.69f)
                lineToRelative(-2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(4f, 4f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(2.72f, -2.72f)
                horizontalLineToRelative(-7.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _FolderArrowRight32!!
    }

@Suppress("ObjectPropertyName")
private var _FolderArrowRight32: ImageVector? = null
