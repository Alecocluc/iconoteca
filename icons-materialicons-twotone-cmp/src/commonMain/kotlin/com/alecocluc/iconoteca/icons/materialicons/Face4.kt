package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Face4: ImageVector
    get() {
        if (_Face4 != null) {
            return _Face4!!
        }
        _Face4 = ImageVector.Builder(
            name = "Face4",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4.42f, 9.47f)
                arcToRelative(8.046f, 8.046f, 0f, false, false, 3.66f, -4.44f)
                arcToRelative(8.046f, 8.046f, 0f, false, false, -3.66f, 4.44f)
                close()
                moveTo(17.5f, 8f)
                curveToRelative(0.46f, 0f, 0.91f, -0.05f, 1.34f, -0.12f)
                curveTo(17.44f, 5.56f, 14.9f, 4f, 12f, 4f)
                curveToRelative(-0.46f, 0f, -0.91f, 0.05f, -1.34f, 0.12f)
                curveTo(12.06f, 6.44f, 14.6f, 8f, 17.5f, 8f)
                close()
                moveTo(7.35f, 3.15f)
                curveTo(6.8f, 2.46f, 5.95f, 2f, 5f, 2f)
                curveTo(3.35f, 2f, 2f, 3.35f, 2f, 5f)
                curveToRelative(0f, 0.95f, 0.46f, 1.8f, 1.15f, 2.35f)
                curveToRelative(0.94f, -1.79f, 2.41f, -3.26f, 4.2f, -4.2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveToRelative(-0.96f, 0f, -1.88f, 0.14f, -2.75f, 0.39f)
                arcTo(4.986f, 4.986f, 0f, false, false, 5f, 0f)
                curveTo(2.24f, 0f, 0f, 2.24f, 0f, 5f)
                curveToRelative(0f, 1.8f, 0.96f, 3.37f, 2.39f, 4.25f)
                curveTo(2.14f, 10.12f, 2f, 11.04f, 2f, 12f)
                curveToRelative(0f, 5.52f, 4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 2f)
                curveToRelative(2.9f, 0f, 5.44f, 1.56f, 6.84f, 3.88f)
                curveToRelative(-0.43f, 0.07f, -0.88f, 0.12f, -1.34f, 0.12f)
                curveToRelative(-2.9f, 0f, -5.44f, -1.56f, -6.84f, -3.88f)
                curveToRelative(0.43f, -0.07f, 0.88f, -0.12f, 1.34f, -0.12f)
                close()
                moveTo(2f, 5f)
                curveToRelative(0f, -1.65f, 1.35f, -3f, 3f, -3f)
                curveToRelative(0.95f, 0f, 1.8f, 0.46f, 2.35f, 1.15f)
                curveToRelative(-1.79f, 0.94f, -3.26f, 2.41f, -4.2f, 4.2f)
                curveTo(2.46f, 6.8f, 2f, 5.95f, 2f, 5f)
                close()
                moveToRelative(6.08f, 0.03f)
                arcToRelative(8.046f, 8.046f, 0f, false, true, -3.66f, 4.44f)
                arcToRelative(8.046f, 8.046f, 0f, false, true, 3.66f, -4.44f)
                close()
                moveTo(12f, 20f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                curveToRelative(0f, -0.05f, 0.01f, -0.1f, 0.01f, -0.15f)
                curveToRelative(2.6f, -0.98f, 4.68f, -2.99f, 5.74f, -5.55f)
                arcToRelative(9.942f, 9.942f, 0f, false, false, 9.92f, 3.46f)
                curveToRelative(0.21f, 0.71f, 0.33f, 1.46f, 0.33f, 2.24f)
                curveToRelative(0f, 4.41f, -3.59f, 8f, -8f, 8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 13f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 13f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                close()
            }
        }.build()
        return _Face4!!
    }

@Suppress("ObjectPropertyName")
private var _Face4: ImageVector? = null
