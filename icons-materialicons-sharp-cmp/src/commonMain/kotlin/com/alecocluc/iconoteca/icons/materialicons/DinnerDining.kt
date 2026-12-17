package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.DinnerDining: ImageVector
    get() {
        if (_DinnerDining != null) {
            return _DinnerDining!!
        }
        _DinnerDining = ImageVector.Builder(
            name = "DinnerDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(2f, 19f)
                lineToRelative(2f, 2f)
                horizontalLineToRelative(16f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(1f, -1f)
                horizontalLineToRelative(16.97f)
                curveToRelative(0.29f, -3.26f, -2.28f, -6f, -5.48f, -6f)
                curveToRelative(-2.35f, 0f, -4.35f, 1.48f, -5.14f, 3.55f)
                curveToRelative(-0.41f, -0.23f, -0.87f, -0.38f, -1.35f, -0.47f)
                verticalLineTo(9f)
                horizontalLineToRelative(4f)
                verticalLineTo(6.75f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-9f)
                verticalLineTo(3f)
                horizontalLineTo(3f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(0.75f)
                horizontalLineTo(3f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(0.75f)
                horizontalLineTo(3f)
                verticalLineTo(9f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(7.39f)
                curveToRelative(-0.44f, 0.46f, -0.78f, 1f, -1f, 1.61f)
                close()
                moveTo(8f, 7.5f)
                verticalLineToRelative(-0.75f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.75f)
                horizontalLineTo(8f)
                close()
                moveToRelative(2f, -2.25f)
                horizontalLineTo(8f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.75f)
                close()
                moveTo(5.5f, 4.5f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(-1f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(0f, 2.25f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-0.75f)
                close()
                moveTo(6.5f, 9f)
                verticalLineToRelative(6.06f)
                curveToRelative(-0.35f, 0.06f, -0.68f, 0.17f, -1f, 0.3f)
                verticalLineTo(9f)
                horizontalLineToRelative(1f)
                close()
            }
        }.build()
        return _DinnerDining!!
    }

@Suppress("ObjectPropertyName")
private var _DinnerDining: ImageVector? = null
