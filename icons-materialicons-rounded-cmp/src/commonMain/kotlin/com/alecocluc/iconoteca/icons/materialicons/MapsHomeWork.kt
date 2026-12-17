package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MapsHomeWork: ImageVector
    get() {
        if (_MapsHomeWork != null) {
            return _MapsHomeWork!!
        }
        _MapsHomeWork = ImageVector.Builder(
            name = "MapsHomeWork",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.16f, 10.4f)
                lineToRelative(-5f, -3.57f)
                curveToRelative(-0.7f, -0.5f, -1.63f, -0.5f, -2.32f, 0f)
                lineToRelative(-5f, 3.57f)
                curveToRelative(-0.53f, 0.38f, -0.84f, 0.98f, -0.84f, 1.63f)
                verticalLineTo(20f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-7.97f)
                curveToRelative(0f, -0.65f, -0.31f, -1.25f, -0.84f, -1.63f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.03f, 3f)
                horizontalLineToRelative(-9.06f)
                curveTo(10.88f, 3f, 10f, 3.88f, 10f, 4.97f)
                lineToRelative(0.09f, 0.09f)
                curveToRelative(0.08f, 0.05f, 0.16f, 0.09f, 0.24f, 0.14f)
                lineToRelative(5f, 3.57f)
                curveToRelative(0.76f, 0.54f, 1.3f, 1.34f, 1.54f, 2.23f)
                horizontalLineTo(19f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4.03f)
                curveToRelative(1.09f, 0f, 1.97f, -0.88f, 1.97f, -1.97f)
                verticalLineTo(4.97f)
                curveTo(23f, 3.88f, 22.12f, 3f, 21.03f, 3f)
                close()
                moveTo(19f, 9f)
                horizontalLineToRelative(-2f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _MapsHomeWork!!
    }

@Suppress("ObjectPropertyName")
private var _MapsHomeWork: ImageVector? = null
