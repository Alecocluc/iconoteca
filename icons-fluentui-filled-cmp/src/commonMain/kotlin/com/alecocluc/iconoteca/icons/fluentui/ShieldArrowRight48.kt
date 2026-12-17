package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldArrowRight48: ImageVector
    get() {
        if (_ShieldArrowRight48 != null) {
            return _ShieldArrowRight48!!
        }
        _ShieldArrowRight48 = ImageVector.Builder(
            name = "ShieldArrowRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.13f, 4.35f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.73f, 0f)
                curveToRelative(2.76f, 2.64f, 6.69f, 4.08f, 10.04f, 4.84f)
                arcToRelative(35.65f, 35.65f, 0f, false, false, 5.88f, 0.81f)
                curveToRelative(0.68f, 0.02f, 1.22f, 0.57f, 1.22f, 1.25f)
                verticalLineTo(21f)
                curveToRelative(0f, 0.98f, -0.05f, 1.96f, -0.16f, 2.94f)
                arcToRelative(13f, 13f, 0f, false, false, -16.55f, 19.7f)
                lineToRelative(-0.92f, 0.3f)
                curveToRelative(-0.24f, 0.08f, -0.5f, 0.08f, -0.74f, 0f)
                curveToRelative(-6.24f, -1.95f, -10.67f, -5.29f, -13.53f, -9.42f)
                arcTo(23.95f, 23.95f, 0f, false, true, 6f, 20.75f)
                verticalLineToRelative(-9.5f)
                arcTo(1.25f, 1.25f, 0f, false, true, 7.32f, 10f)
                arcToRelative(17.66f, 17.66f, 0f, false, false, 1.58f, -0.12f)
                curveToRelative(1.06f, -0.11f, 2.54f, -0.32f, 4.2f, -0.7f)
                curveToRelative(3.35f, -0.75f, 7.28f, -2.19f, 10.03f, -4.83f)
                close()
                moveTo(35f, 24f)
                arcToRelative(11f, 11f, 0f, true, true, 0f, 22f)
                arcToRelative(11f, 11f, 0f, false, true, 0f, -22f)
                close()
                moveToRelative(-8f, 11f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(11.59f)
                lineToRelative(-3.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(5f, -5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-5f, -5f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.4f)
                lineToRelative(3.3f, 3.3f)
                horizontalLineTo(28f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
            }
        }.build()
        return _ShieldArrowRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldArrowRight48: ImageVector? = null
