package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.DinnerDining: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(17.08f, 15.14f)
                arcTo(3.44f, 3.44f, 0f, false, false, 14.5f, 14f)
                curveToRelative(-1.35f, 0f, -2.58f, 0.79f, -3.16f, 2f)
                horizontalLineToRelative(6.32f)
                curveToRelative(-0.14f, -0.31f, -0.34f, -0.6f, -0.58f, -0.86f)
                close()
            }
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
                horizontalLineToRelative(1.75f)
                curveTo(10.99f, 9f, 12f, 7.99f, 12f, 6.75f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-9f)
                curveTo(12f, 4.01f, 10.99f, 3f, 9.75f, 3f)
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
                moveToRelative(11.5f, -4f)
                curveToRelative(0.99f, 0f, 1.91f, 0.4f, 2.58f, 1.14f)
                curveToRelative(0.24f, 0.26f, 0.44f, 0.55f, 0.58f, 0.86f)
                horizontalLineToRelative(-6.32f)
                curveToRelative(0.58f, -1.21f, 1.81f, -2f, 3.16f, -2f)
                close()
                moveTo(8f, 4.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.75f)
                horizontalLineTo(8f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(0f, 2.25f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.75f)
                horizontalLineTo(8f)
                verticalLineToRelative(-0.75f)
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
                moveTo(5.5f, 9f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(6.06f)
                curveToRelative(-0.35f, 0.06f, -0.68f, 0.17f, -1f, 0.3f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _DinnerDining!!
    }

@Suppress("ObjectPropertyName")
private var _DinnerDining: ImageVector? = null
