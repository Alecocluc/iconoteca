package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Calendar: ImageVector
    get() {
        if (_Calendar != null) {
            return _Calendar!!
        }
        _Calendar = ImageVector.Builder(
            name = "Calendar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 34f)
                horizontalLineTo(182f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(34f)
                horizontalLineTo(86f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(34f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 208f, 34f)
                close()
                moveTo(48f, 46f)
                horizontalLineTo(74f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(46f)
                horizontalLineToRelative(84f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(46f)
                horizontalLineToRelative(26f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(82f)
                horizontalLineTo(46f)
                verticalLineTo(48f)
                arcTo(2f, 2f, 0f, false, true, 48f, 46f)
                close()
                moveTo(208f, 210f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(94f)
                horizontalLineTo(210f)
                verticalLineTo(208f)
                arcTo(2f, 2f, 0f, false, true, 208f, 210f)
                close()
                moveToRelative(-98f, -90f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(129.71f)
                lineToRelative(-7.32f, 3.66f)
                arcToRelative(6f, 6f, 0f, true, true, -5.36f, -10.74f)
                lineToRelative(16f, -8f)
                arcTo(6f, 6f, 0f, false, true, 110f, 120f)
                close()
                moveToRelative(59.57f, 29.25f)
                lineTo(148f, 178f)
                horizontalLineToRelative(20f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, true, -4.8f, -9.6f)
                lineTo(160f, 142f)
                arcToRelative(10f, 10f, 0f, true, false, -16.65f, -11f)
                arcTo(6f, 6f, 0f, true, true, 133f, 125f)
                arcToRelative(22f, 22f, 0f, true, true, 36.62f, 24.26f)
                close()
            }
        }.build()
        return _Calendar!!
    }

@Suppress("ObjectPropertyName")
private var _Calendar: ImageVector? = null
