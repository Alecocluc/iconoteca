package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.OpenInNewOff: ImageVector
    get() {
        if (_OpenInNewOff != null) {
            return _OpenInNewOff!!
        }
        _OpenInNewOff = ImageVector.Builder(
            name = "OpenInNewOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.79f, 5.8f)
                lineTo(14f, 3f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(7f)
                lineToRelative(-2.79f, -2.8f)
                lineToRelative(-4.09f, 4.09f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(4.08f, -4.08f)
                close()
                moveTo(19f, 12f)
                verticalLineToRelative(4.17f)
                lineToRelative(2f, 2f)
                verticalLineTo(12f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0.78f, 10.61f)
                lineTo(18.17f, 21f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5.83f)
                lineTo(1.39f, 4.22f)
                lineTo(2.8f, 2.81f)
                lineToRelative(18.38f, 18.38f)
                lineToRelative(-1.4f, 1.42f)
                close()
                moveTo(16.17f, 19f)
                lineToRelative(-4.88f, -4.88f)
                lineToRelative(-1.59f, 1.59f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(1.59f, -1.59f)
                lineTo(5f, 7.83f)
                verticalLineTo(19f)
                horizontalLineToRelative(11.17f)
                close()
                moveTo(7.83f, 5f)
                horizontalLineTo(12f)
                verticalLineTo(3f)
                horizontalLineTo(5.83f)
                lineToRelative(2f, 2f)
                close()
            }
        }.build()
        return _OpenInNewOff!!
    }

@Suppress("ObjectPropertyName")
private var _OpenInNewOff: ImageVector? = null
