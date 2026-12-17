package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FitnessCenter: ImageVector
    get() {
        if (_FitnessCenter != null) {
            return _FitnessCenter!!
        }
        _FitnessCenter = ImageVector.Builder(
            name = "FitnessCenter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.57f, 14.86f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-0.02f, -0.02f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(17f, 15.57f)
                lineTo(8.43f, 7f)
                lineToRelative(2.86f, -2.86f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-0.02f, -0.02f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-0.72f, 0.72f)
                lineToRelative(-0.72f, -0.72f)
                curveToRelative(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0f)
                lineTo(5.57f, 4.14f)
                lineToRelative(-0.72f, -0.72f)
                arcToRelative(1.02f, 1.02f, 0f, false, false, -1.43f, 0f)
                arcToRelative(1.02f, 1.02f, 0f, false, false, 0f, 1.43f)
                lineToRelative(0.72f, 0.72f)
                lineTo(2.71f, 7f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(0.72f, 0.72f)
                lineToRelative(-0.72f, 0.73f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(0.02f, 0.02f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineTo(7f, 8.43f)
                lineTo(15.57f, 17f)
                lineToRelative(-2.86f, 2.86f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(0.02f, 0.02f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(0.72f, -0.72f)
                lineToRelative(0.72f, 0.72f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(1.43f, -1.43f)
                lineToRelative(0.72f, 0.72f)
                curveToRelative(0.39f, 0.39f, 1.04f, 0.39f, 1.43f, 0f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.04f, 0f, -1.43f)
                lineToRelative(-0.72f, -0.72f)
                lineTo(21.29f, 17f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-0.72f, -0.73f)
                close()
            }
        }.build()
        return _FitnessCenter!!
    }

@Suppress("ObjectPropertyName")
private var _FitnessCenter: ImageVector? = null
