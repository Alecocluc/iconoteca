package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CommentsDisabled: ImageVector
    get() {
        if (_CommentsDisabled != null) {
            return _CommentsDisabled!!
        }
        _CommentsDisabled = ImageVector.Builder(
            name = "CommentsDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6.83f, 4f)
                horizontalLineTo(20f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(-1.17f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-3.17f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(18f)
                verticalLineTo(9f)
                horizontalLineToRelative(-6.17f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(18f)
                verticalLineTo(6f)
                horizontalLineTo(8.83f)
                lineToRelative(-2f, -2f)
                close()
                moveToRelative(6.34f, 12f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3.17f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(6f)
                verticalLineTo(9f)
                horizontalLineToRelative(0.17f)
                lineTo(4f, 6.83f)
                verticalLineTo(16f)
                horizontalLineToRelative(9.17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.83f, 16f)
                horizontalLineTo(20f)
                verticalLineTo(4f)
                horizontalLineTo(6.83f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(20f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(15.17f)
                lineTo(18.83f, 16f)
                close()
                moveTo(18f, 6f)
                horizontalLineTo(8.83f)
                lineToRelative(2f, 2f)
                horizontalLineTo(18f)
                verticalLineTo(6f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(-6.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(18f)
                verticalLineTo(9f)
                close()
                moveToRelative(0f, 5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-3.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(18f)
                close()
                moveToRelative(3.9f, 7.9f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(15.17f, 18f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(4.83f)
                lineTo(0.69f, 3.51f)
                lineTo(2.1f, 2.1f)
                lineToRelative(19.8f, 19.8f)
                close()
                moveTo(13.17f, 16f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3.17f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(6f)
                verticalLineTo(9f)
                horizontalLineToRelative(0.17f)
                lineTo(4f, 6.83f)
                verticalLineTo(16f)
                horizontalLineToRelative(9.17f)
                close()
            }
        }.build()
        return _CommentsDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _CommentsDisabled: ImageVector? = null
