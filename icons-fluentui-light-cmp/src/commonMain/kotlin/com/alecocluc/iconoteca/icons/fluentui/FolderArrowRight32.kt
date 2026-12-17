package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.FolderArrowRight32: ImageVector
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
                moveTo(3f, 12f)
                horizontalLineToRelative(7.6f)
                curveToRelative(0.71f, 0f, 1.4f, -0.31f, 1.87f, -0.85f)
                lineTo(15.23f, 8f)
                horizontalLineTo(25.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(4.02f)
                curveToRelative(0.35f, 0.23f, 0.69f, 0.49f, 1f, 0.77f)
                verticalLineTo(11.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 7f)
                horizontalLineTo(14.7f)
                lineToRelative(-2.26f, -2.27f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.67f, 4f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 8.5f)
                verticalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 28f)
                horizontalLineToRelative(10.02f)
                arcToRelative(9f, 9f, 0f, false, true, -0.58f, -1f)
                horizontalLineTo(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 23.5f)
                verticalLineTo(12f)
                close()
                moveToRelative(0f, -3.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(4.17f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineToRelative(2.35f, 2.35f)
                lineToRelative(-2.36f, 2.7f)
                curveToRelative(-0.28f, 0.32f, -0.7f, 0.51f, -1.13f, 0.51f)
                horizontalLineTo(3f)
                verticalLineTo(8.5f)
                close()
                moveTo(31.5f, 23f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 15f, 0f)
                close()
                moveToRelative(-12.25f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.69f)
                lineToRelative(-2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(4f, -4f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-4f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(26.94f, 22f)
                horizontalLineToRelative(-7.69f)
                close()
            }
        }.build()
        return _FolderArrowRight32!!
    }

@Suppress("ObjectPropertyName")
private var _FolderArrowRight32: ImageVector? = null
