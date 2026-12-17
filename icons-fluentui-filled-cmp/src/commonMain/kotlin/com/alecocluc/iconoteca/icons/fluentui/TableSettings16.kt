package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSettings16: ImageVector
    get() {
        if (_TableSettings16 != null) {
            return _TableSettings16!!
        }
        _TableSettings16 = ImageVector.Builder(
            name = "TableSettings16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(3f)
                verticalLineTo(2f)
                horizontalLineToRelative(-0.5f)
                close()
                moveTo(6f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                close()
                moveTo(5f, 6f)
                horizontalLineTo(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3f)
                verticalLineTo(6f)
                close()
                moveToRelative(1f, 1.34f)
                curveToRelative(0.37f, -0.52f, 0.82f, -0.97f, 1.34f, -1.34f)
                horizontalLineTo(6f)
                verticalLineToRelative(1.34f)
                close()
                moveTo(5f, 11f)
                horizontalLineTo(2f)
                verticalLineToRelative(0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineTo(5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(9f, -6f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineTo(11f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                close()
                moveTo(8.06f, 7.44f)
                arcToRelative(2f, 2f, 0f, false, true, -1.43f, 2.48f)
                lineToRelative(-0.46f, 0.12f)
                arcToRelative(4.71f, 4.71f, 0f, false, false, 0.01f, 1.01f)
                lineToRelative(0.35f, 0.09f)
                arcTo(2f, 2f, 0f, false, true, 8f, 13.66f)
                lineToRelative(-0.13f, 0.42f)
                curveToRelative(0.26f, 0.2f, 0.54f, 0.38f, 0.84f, 0.52f)
                lineToRelative(0.32f, -0.35f)
                arcToRelative(2f, 2f, 0f, false, true, 2.91f, 0f)
                lineToRelative(0.34f, 0.36f)
                curveToRelative(0.3f, -0.13f, 0.57f, -0.3f, 0.82f, -0.5f)
                lineToRelative(-0.16f, -0.55f)
                arcToRelative(2f, 2f, 0f, false, true, 1.44f, -2.48f)
                lineToRelative(0.46f, -0.12f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, -0.01f, -1.01f)
                lineToRelative(-0.35f, -0.09f)
                arcTo(2f, 2f, 0f, false, true, 13f, 7.34f)
                lineToRelative(0.13f, -0.42f)
                curveToRelative(-0.26f, -0.2f, -0.54f, -0.38f, -0.84f, -0.52f)
                lineToRelative(-0.32f, 0.35f)
                arcToRelative(2f, 2f, 0f, false, true, -2.91f, 0f)
                lineToRelative(-0.34f, -0.36f)
                curveToRelative(-0.3f, 0.13f, -0.57f, 0.3f, -0.82f, 0.5f)
                lineToRelative(0.15f, 0.55f)
                close()
                moveToRelative(2.44f, 4.06f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _TableSettings16!!
    }

@Suppress("ObjectPropertyName")
private var _TableSettings16: ImageVector? = null
