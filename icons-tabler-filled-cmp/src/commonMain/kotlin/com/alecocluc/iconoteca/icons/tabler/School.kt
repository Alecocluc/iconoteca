package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.School: ImageVector
    get() {
        if (_School != null) {
            return _School!!
        }
        _School = ImageVector.Builder(
            name = "School",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 13.431f)
                verticalLineToRelative(2.569f)
                curveToRelative(0f, 2.398f, -3.205f, 4f, -7f, 4f)
                reflectiveCurveToRelative(-7f, -1.602f, -7f, -4f)
                verticalLineToRelative(-2.569f)
                lineToRelative(5.886f, 2.354f)
                arcToRelative(3f, 3f, 0f, false, false, 2.011f, 0.078f)
                lineToRelative(0.217f, -0.078f)
                close()
                moveToRelative(2f, -2.955f)
                lineToRelative(-8.629f, 3.452f)
                arcToRelative(1f, 1f, 0f, false, true, -0.742f, 0f)
                lineToRelative(-10f, -4f)
                curveToRelative(-0.839f, -0.335f, -0.839f, -1.521f, 0f, -1.856f)
                lineToRelative(10f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.245f, -0.064f)
                lineToRelative(0.126f, -0.008f)
                lineToRelative(0.126f, 0.008f)
                arcToRelative(1f, 1f, 0f, false, true, 0.245f, 0.064f)
                lineToRelative(10.032f, 4.013f)
                lineToRelative(0.108f, 0.055f)
                lineToRelative(0.099f, 0.068f)
                lineToRelative(0.088f, 0.076f)
                lineToRelative(0.075f, 0.082f)
                lineToRelative(0.035f, 0.044f)
                lineToRelative(0.073f, 0.115f)
                lineToRelative(0.052f, 0.115f)
                lineToRelative(0.034f, 0.102f)
                lineToRelative(0.025f, 0.135f)
                lineToRelative(0.006f, 0.058f)
                lineToRelative(0.002f, 6.065f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
            }
        }.build()
        return _School!!
    }

@Suppress("ObjectPropertyName")
private var _School: ImageVector? = null
