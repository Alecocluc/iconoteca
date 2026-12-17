package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonVoice24: ImageVector
    get() {
        if (_PersonVoice24 != null) {
            return _PersonVoice24!!
        }
        _PersonVoice24 = ImageVector.Builder(
            name = "PersonVoice24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.4f, 0.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.01f, 0.3f)
                arcToRelative(12.94f, 12.94f, 0f, false, true, 0f, 12.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.32f, -0.72f)
                arcToRelative(11.45f, 11.45f, 0f, false, false, 0f, -11.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.3f, -1.01f)
                close()
                moveToRelative(-3.11f, 2.6f)
                curveToRelative(0.38f, -0.17f, 0.82f, 0f, 0.99f, 0.38f)
                arcToRelative(8.97f, 8.97f, 0f, false, true, 0f, 7.1f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.38f, -0.6f)
                arcToRelative(7.47f, 7.47f, 0f, false, false, 0f, -5.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.39f, -0.99f)
                close()
                moveTo(18f, 16.24f)
                curveTo(18f, 15f, 17f, 14f, 15.75f, 14f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, 0.18f, 1.13f, 0.51f, 1.6f)
                curveTo(4.06f, 20.92f, 6.58f, 22f, 10f, 22f)
                reflectiveCurveToRelative(5.94f, -1.07f, 7.5f, -3.23f)
                curveToRelative(0.32f, -0.47f, 0.5f, -1.03f, 0.5f, -1.6f)
                verticalLineToRelative(-0.92f)
                close()
                moveTo(15f, 7f)
                arcTo(5f, 5f, 0f, true, false, 5f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
            }
        }.build()
        return _PersonVoice24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonVoice24: ImageVector? = null
