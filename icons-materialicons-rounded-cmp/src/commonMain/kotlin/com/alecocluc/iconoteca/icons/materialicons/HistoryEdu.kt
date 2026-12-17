package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HistoryEdu: ImageVector
    get() {
        if (_HistoryEdu != null) {
            return _HistoryEdu!!
        }
        _HistoryEdu = ImageVector.Builder(
            name = "HistoryEdu",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 5f)
                verticalLineToRelative(0.38f)
                curveToRelative(-0.83f, -0.33f, -1.72f, -0.5f, -2.61f, -0.5f)
                curveToRelative(-1.42f, 0f, -2.84f, 0.43f, -4.05f, 1.29f)
                curveToRelative(-0.51f, 0.36f, -0.57f, 1.09f, -0.13f, 1.53f)
                lineToRelative(2.57f, 2.57f)
                horizontalLineToRelative(1.11f)
                verticalLineToRelative(1.11f)
                curveToRelative(0.86f, 0.86f, 1.98f, 1.31f, 3.11f, 1.36f)
                verticalLineTo(15f)
                horizontalLineTo(7f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(1.66f, 0f, 3f, -1.34f, 3f, -3f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(10f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                close()
                moveToRelative(-1.11f, 5.41f)
                verticalLineTo(8.26f)
                horizontalLineTo(5.61f)
                lineTo(4.57f, 7.22f)
                arcToRelative(5.07f, 5.07f, 0f, false, true, 1.82f, -0.34f)
                curveToRelative(1.34f, 0f, 2.59f, 0.52f, 3.54f, 1.46f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(-0.2f, 0.2f)
                arcToRelative(2.7f, 2.7f, 0f, false, true, -1.92f, 0.8f)
                curveToRelative(-0.47f, 0f, -0.93f, -0.12f, -1.33f, -0.34f)
                close()
                moveTo(19f, 17f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-2.59f)
                curveToRelative(0.57f, -0.23f, 1.1f, -0.57f, 1.56f, -1.03f)
                lineToRelative(0.2f, -0.2f)
                lineTo(15.59f, 14f)
                horizontalLineTo(17f)
                verticalLineToRelative(-1.41f)
                lineToRelative(-6f, -5.97f)
                verticalLineTo(6f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(11f)
                close()
            }
        }.build()
        return _HistoryEdu!!
    }

@Suppress("ObjectPropertyName")
private var _HistoryEdu: ImageVector? = null
