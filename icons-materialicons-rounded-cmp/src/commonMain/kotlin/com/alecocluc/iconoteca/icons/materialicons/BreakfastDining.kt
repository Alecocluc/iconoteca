package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BreakfastDining: ImageVector
    get() {
        if (_BreakfastDining != null) {
            return _BreakfastDining!!
        }
        _BreakfastDining = ImageVector.Builder(
            name = "BreakfastDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 3f)
                horizontalLineTo(6f)
                curveTo(3.79f, 3f, 2f, 4.79f, 2f, 7f)
                curveToRelative(0f, 1.48f, 0.81f, 2.75f, 2f, 3.45f)
                verticalLineTo(19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-8.55f)
                curveToRelative(1.19f, -0.69f, 2f, -1.97f, 2f, -3.45f)
                curveToRelative(0f, -2.21f, -1.79f, -4f, -4f, -4f)
                close()
                moveToRelative(-2.29f, 10.7f)
                lineToRelative(-3f, 3f)
                curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.42f, 0f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 0f, -1.41f)
                lineToRelative(3f, -3f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.41f, 0f)
                lineToRelative(3f, 3f)
                curveToRelative(0.4f, 0.39f, 0.4f, 1.02f, 0.01f, 1.41f)
                close()
            }
        }.build()
        return _BreakfastDining!!
    }

@Suppress("ObjectPropertyName")
private var _BreakfastDining: ImageVector? = null
