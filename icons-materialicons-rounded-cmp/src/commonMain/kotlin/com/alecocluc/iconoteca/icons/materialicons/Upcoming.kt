package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Upcoming: ImageVector
    get() {
        if (_Upcoming != null) {
            return _Upcoming!!
        }
        _Upcoming = ImageVector.Builder(
            name = "Upcoming",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.45f, 6.55f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, -1.39f, 0f)
                lineTo(16.89f, 8.7f)
                arcToRelative(0.972f, 0.972f, 0f, false, false, 0f, 1.39f)
                lineToRelative(0.01f, 0.01f)
                curveToRelative(0.39f, 0.39f, 1.01f, 0.39f, 1.4f, 0f)
                curveToRelative(0.62f, -0.63f, 1.52f, -1.54f, 2.15f, -2.17f)
                curveToRelative(0.38f, -0.38f, 0.38f, -1f, 0f, -1.38f)
                close()
                moveTo(12.02f, 3f)
                horizontalLineToRelative(-0.03f)
                curveToRelative(-0.55f, 0f, -0.99f, 0.44f, -0.99f, 0.98f)
                verticalLineToRelative(3.03f)
                curveToRelative(0f, 0.55f, 0.44f, 0.99f, 0.98f, 0.99f)
                horizontalLineToRelative(0.03f)
                curveToRelative(0.55f, 0f, 0.99f, -0.44f, 0.99f, -0.98f)
                verticalLineTo(3.98f)
                curveToRelative(0f, -0.54f, -0.44f, -0.98f, -0.98f, -0.98f)
                close()
                moveTo(7.1f, 10.11f)
                lineToRelative(0.01f, -0.01f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, 0f, -1.39f)
                lineTo(4.96f, 6.54f)
                arcToRelative(0.972f, 0.972f, 0f, false, false, -1.39f, 0f)
                lineToRelative(-0.02f, 0.01f)
                arcToRelative(0.972f, 0.972f, 0f, false, false, 0f, 1.39f)
                curveToRelative(0.63f, 0.62f, 1.53f, 1.54f, 2.15f, 2.17f)
                curveToRelative(0.39f, 0.38f, 1.02f, 0.38f, 1.4f, 0f)
                close()
                moveTo(12f, 15f)
                curveToRelative(-1.24f, 0f, -2.31f, -0.75f, -2.76f, -1.83f)
                curveToRelative(-0.32f, -0.74f, -1.1f, -1.17f, -1.9f, -1.17f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-3.34f)
                curveToRelative(-0.8f, 0f, -1.58f, 0.43f, -1.9f, 1.17f)
                arcTo(2.985f, 2.985f, 0f, false, true, 12f, 15f)
            }
        }.build()
        return _Upcoming!!
    }

@Suppress("ObjectPropertyName")
private var _Upcoming: ImageVector? = null
