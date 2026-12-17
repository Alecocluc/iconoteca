package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GroupDismiss24: ImageVector
    get() {
        if (_GroupDismiss24 != null) {
            return _GroupDismiss24!!
        }
        _GroupDismiss24 = ImageVector.Builder(
            name = "GroupDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 5f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(14f, 0f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(7f, 19f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(8f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, -0.17f, 1f)
                horizontalLineToRelative(4.67f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(-1.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9f, 11.5f)
                verticalLineTo(13f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(7.83f)
                arcToRelative(3f, 3f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(4.67f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 15f)
                horizontalLineTo(9f)
                verticalLineToRelative(2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -0.5f, -2.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.89f, 0f, 1.73f, 0.18f, 2.5f, 0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 17.5f, 9f)
                horizontalLineTo(15f)
                verticalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 4f)
                horizontalLineTo(7.83f)
                arcTo(3f, 3f, 0f, false, true, 8f, 5f)
                close()
                moveToRelative(15f, 12.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-7.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.64f, 1.65f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.65f, -1.64f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.64f, -1.65f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.65f, 1.64f)
                lineToRelative(-1.65f, -1.64f)
                close()
            }
        }.build()
        return _GroupDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _GroupDismiss24: ImageVector? = null
