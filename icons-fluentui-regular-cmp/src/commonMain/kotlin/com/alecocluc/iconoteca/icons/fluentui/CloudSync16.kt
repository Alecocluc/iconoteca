package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudSync16: ImageVector
    get() {
        if (_CloudSync16 != null) {
            return _CloudSync16!!
        }
        _CloudSync16 = ImageVector.Builder(
            name = "CloudSync16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                horizontalLineToRelative(0.77f)
                curveToRelative(0.03f, 0.34f, 0.1f, 0.68f, 0.19f, 1f)
                horizontalLineToRelative(-0.96f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -0.22f, -6.5f)
                arcToRelative(4f, 4f, 0f, false, true, 7.89f, -0.32f)
                curveToRelative(-0.35f, -0.09f, -0.71f, -0.15f, -1.09f, -0.17f)
                arcTo(3f, 3f, 0f, false, false, 8f, 3f)
                close()
                moveToRelative(2.5f, 12f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveTo(13f, 8f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.47f)
                arcToRelative(2f, 2f, 0f, false, false, -2.57f, 0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, -0.6f)
                arcToRelative(3f, 3f, 0f, false, true, 3.9f, -0.8f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(-4.5f, 5.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 8f, 13f)
                verticalLineToRelative(-1.24f)
                arcToRelative(0.47f, 0.47f, 0f, false, true, 0f, -0.02f)
                verticalLineToRelative(-0.24f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.47f)
                arcToRelative(2f, 2f, 0f, false, false, 2.57f, -0.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.8f, 0.6f)
                arcToRelative(3f, 3f, 0f, false, true, -3.9f, 0.8f)
                verticalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _CloudSync16!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSync16: ImageVector? = null
