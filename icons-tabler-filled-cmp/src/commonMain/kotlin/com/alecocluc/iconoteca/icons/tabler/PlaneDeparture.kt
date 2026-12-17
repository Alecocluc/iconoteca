package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.PlaneDeparture: ImageVector
    get() {
        if (_PlaneDeparture != null) {
            return _PlaneDeparture!!
        }
        _PlaneDeparture = ImageVector.Builder(
            name = "PlaneDeparture",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.674f, 3.827f)
                lineToRelative(5.267f, 5.315f)
                lineToRelative(4.25f, -1.139f)
                arcToRelative(3f, 3f, 0f, true, true, 1.572f, 5.79f)
                lineToRelative(-14.49f, 3.883f)
                arcToRelative(1f, 1f, 0f, false, true, -1.006f, -0.303f)
                lineToRelative(-4.45f, -5.02f)
                arcToRelative(1f, 1f, 0f, false, true, 0.49f, -1.629f)
                lineToRelative(2.896f, -0.776f)
                arcToRelative(1f, 1f, 0f, false, true, 0.759f, 0.1f)
                lineToRelative(2.091f, 1.207f)
                lineToRelative(1.217f, -0.326f)
                lineToRelative(-3.062f, -5.107f)
                arcToRelative(1f, 1f, 0f, false, true, 0.599f, -1.48f)
                lineToRelative(2.898f, -0.777f)
                arcToRelative(1f, 1f, 0f, false, true, 0.97f, 0.262f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 21f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-18f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
            }
        }.build()
        return _PlaneDeparture!!
    }

@Suppress("ObjectPropertyName")
private var _PlaneDeparture: ImageVector? = null
