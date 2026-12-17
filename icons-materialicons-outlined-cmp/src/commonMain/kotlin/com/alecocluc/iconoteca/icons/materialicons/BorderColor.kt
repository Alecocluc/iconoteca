package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.BorderColor: ImageVector
    get() {
        if (_BorderColor != null) {
            return _BorderColor!!
        }
        _BorderColor = ImageVector.Builder(
            name = "BorderColor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.81f, 8.94f)
                lineToRelative(-3.75f, -3.75f)
                lineTo(4f, 14.25f)
                verticalLineTo(18f)
                horizontalLineToRelative(3.75f)
                lineToRelative(9.06f, -9.06f)
                close()
                moveTo(6f, 16f)
                verticalLineToRelative(-0.92f)
                lineToRelative(7.06f, -7.06f)
                lineToRelative(0.92f, 0.92f)
                lineTo(6.92f, 16f)
                horizontalLineTo(6f)
                close()
                moveToRelative(13.71f, -9.96f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-2.34f, -2.34f)
                arcToRelative(1.001f, 1.001f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-1.83f, 1.83f)
                lineToRelative(3.75f, 3.75f)
                lineToRelative(1.83f, -1.83f)
                close()
                moveTo(2f, 20f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(4f)
                horizontalLineTo(2f)
                close()
            }
        }.build()
        return _BorderColor!!
    }

@Suppress("ObjectPropertyName")
private var _BorderColor: ImageVector? = null
