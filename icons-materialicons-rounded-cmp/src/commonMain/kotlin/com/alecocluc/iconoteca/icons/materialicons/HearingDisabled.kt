package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HearingDisabled: ImageVector
    get() {
        if (_HearingDisabled != null) {
            return _HearingDisabled!!
        }
        _HearingDisabled = ImageVector.Builder(
            name = "HearingDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.96f, 3.3f)
                arcToRelative(0.983f, 0.983f, 0f, false, true, 0.07f, -1.32f)
                lineToRelative(0.01f, -0.01f)
                curveToRelative(0.42f, -0.42f, 1.12f, -0.38f, 1.49f, 0.08f)
                curveTo(20.07f, 3.94f, 21f, 6.36f, 21f, 9f)
                arcToRelative(11f, 11f, 0f, false, true, -2.36f, 6.81f)
                lineToRelative(-1.43f, -1.43f)
                arcTo(8.962f, 8.962f, 0f, false, false, 19f, 9f)
                curveToRelative(0f, -2.17f, -0.77f, -4.16f, -2.04f, -5.7f)
                close()
                moveTo(7.49f, 4.66f)
                arcTo(5.05f, 5.05f, 0f, false, true, 10f, 4f)
                curveToRelative(2.8f, 0f, 5f, 2.2f, 5f, 5f)
                curveToRelative(0f, 0.8f, -0.23f, 1.69f, -0.63f, 2.54f)
                lineToRelative(1.48f, 1.48f)
                curveToRelative(0.02f, -0.04f, 0.05f, -0.08f, 0.08f, -0.13f)
                curveTo(16.62f, 11.65f, 17f, 10.26f, 17f, 9f)
                curveToRelative(0f, -3.93f, -3.07f, -7f, -7f, -7f)
                curveToRelative(-1.49f, 0f, -2.85f, 0.44f, -3.97f, 1.2f)
                lineToRelative(1.46f, 1.46f)
                close()
                moveTo(10f, 6.5f)
                curveToRelative(-0.21f, 0f, -0.4f, 0.03f, -0.59f, 0.08f)
                lineToRelative(3.01f, 3.01f)
                curveToRelative(0.05f, -0.19f, 0.08f, -0.38f, 0.08f, -0.59f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10f, 6.5f)
                close()
                moveToRelative(10.49f, 13.99f)
                lineTo(3.51f, 3.51f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.1f, 4.92f)
                lineToRelative(1.42f, 1.42f)
                curveToRelative(-0.2f, 0.49f, -0.35f, 1f, -0.43f, 1.54f)
                curveToRelative(-0.1f, 0.59f, 0.38f, 1.12f, 0.97f, 1.12f)
                horizontalLineToRelative(0.04f)
                curveToRelative(0.48f, 0f, 0.89f, -0.35f, 0.96f, -0.82f)
                curveToRelative(0.02f, -0.08f, 0.04f, -0.16f, 0.06f, -0.23f)
                lineToRelative(6.62f, 6.62f)
                curveToRelative(-0.88f, 0.68f, -1.78f, 1.41f, -2.27f, 2.9f)
                curveToRelative(-0.5f, 1.5f, -1f, 2.01f, -1.71f, 2.38f)
                curveToRelative(-0.2f, 0.09f, -0.47f, 0.15f, -0.76f, 0.15f)
                curveToRelative(-0.88f, 0f, -1.63f, -0.58f, -1.9f, -1.37f)
                curveToRelative(-0.13f, -0.39f, -0.53f, -0.63f, -0.95f, -0.63f)
                curveToRelative(-0.66f, 0f, -1.15f, 0.64f, -0.95f, 1.26f)
                arcToRelative(4.008f, 4.008f, 0f, false, false, 5.44f, 2.39f)
                curveToRelative(1.36f, -0.71f, 2.13f, -1.73f, 2.73f, -3.55f)
                curveToRelative(0.32f, -0.98f, 0.9f, -1.43f, 1.71f, -2.05f)
                curveToRelative(0.03f, -0.02f, 0.05f, -0.04f, 0.08f, -0.06f)
                lineToRelative(5.91f, 5.91f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                curveToRelative(0.4f, -0.39f, 0.4f, -1.02f, 0.01f, -1.41f)
                close()
            }
        }.build()
        return _HearingDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _HearingDisabled: ImageVector? = null
