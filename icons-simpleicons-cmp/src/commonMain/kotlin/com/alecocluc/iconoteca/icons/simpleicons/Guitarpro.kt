package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Guitarpro: ImageVector
    get() {
        if (_Guitarpro != null) {
            return _Guitarpro!!
        }
        _Guitarpro = ImageVector.Builder(
            name = "Guitarpro",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.998f, 0f)
                curveTo(6.422f, 0f, 1.773f, 3.573f, 1.773f, 7.295f)
                reflectiveCurveTo(8.561f, 23.973f, 11.998f, 24f)
                curveToRelative(3.435f, 0.027f, 10.218f, -12.971f, 10.229f, -16.705f)
                curveTo(22.227f, 3.575f, 17.575f, 0f, 11.998f, 0f)
                close()
                moveToRelative(3.842f, 5.078f)
                arcToRelative(2.292f, 2.292f, 0f, false, true, 2.389f, 2.34f)
                lineToRelative(0.007f, 1.783f)
                arcToRelative(2.267f, 2.267f, 0f, false, true, -2.265f, 2.342f)
                arcToRelative(2.364f, 2.364f, 0f, false, true, -1.772f, -0.799f)
                verticalLineToRelative(3.115f)
                lineToRelative(-1.746f, 0.239f)
                verticalLineTo(5.375f)
                lineToRelative(1.688f, -0.287f)
                lineToRelative(0.058f, 0.785f)
                arcToRelative(2.292f, 2.292f, 0f, false, true, 1.64f, -0.795f)
                close()
                moveToRelative(-5.555f, 0.035f)
                horizontalLineToRelative(1.7f)
                lineToRelative(-0.005f, 5.953f)
                curveToRelative(0f, 1.736f, -0.931f, 2.973f, -2.58f, 2.973f)
                arcToRelative(4.946f, 4.946f, 0f, false, true, -2.423f, -0.523f)
                lineToRelative(0.207f, -1.748f)
                arcToRelative(3.297f, 3.297f, 0f, false, false, 1.996f, 0.843f)
                arcToRelative(0.946f, 0.946f, 0f, false, false, 1.056f, -0.998f)
                verticalLineToRelative(-0.904f)
                lineToRelative(-0.011f, 0.014f)
                arcToRelative(2.333f, 2.333f, 0f, false, true, -1.77f, 0.806f)
                arcToRelative(2.28f, 2.28f, 0f, false, true, -2.26f, -2.345f)
                verticalLineTo(7.47f)
                arcToRelative(2.285f, 2.285f, 0f, false, true, 4.03f, -1.551f)
                close()
                moveTo(9.082f, 6.385f)
                arcToRelative(1.156f, 1.156f, 0f, false, false, -1.139f, 1.273f)
                verticalLineToRelative(1.26f)
                arcToRelative(1.164f, 1.164f, 0f, false, false, 1.139f, 1.258f)
                arcToRelative(1.183f, 1.183f, 0f, false, false, 1.154f, -1.139f)
                verticalLineTo(7.55f)
                arcToRelative(1.158f, 1.158f, 0f, false, false, -1.154f, -1.153f)
                close()
                moveToRelative(5.98f, 0.008f)
                arcToRelative(1.152f, 1.152f, 0f, false, false, -0.874f, 1.228f)
                verticalLineToRelative(1.33f)
                arcToRelative(1.18f, 1.18f, 0f, false, false, 1.152f, 1.26f)
                arcToRelative(1.166f, 1.166f, 0f, false, false, 1.14f, -1.26f)
                verticalLineToRelative(-1.33f)
                arcToRelative(1.152f, 1.152f, 0f, false, false, -1.418f, -1.228f)
                close()
            }
        }.build()
        return _Guitarpro!!
    }

@Suppress("ObjectPropertyName")
private var _Guitarpro: ImageVector? = null
