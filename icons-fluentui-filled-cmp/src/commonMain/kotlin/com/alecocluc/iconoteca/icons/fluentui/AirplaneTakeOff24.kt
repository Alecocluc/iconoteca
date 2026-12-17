package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AirplaneTakeOff24: ImageVector
    get() {
        if (_AirplaneTakeOff24 != null) {
            return _AirplaneTakeOff24!!
        }
        _AirplaneTakeOff24 = ImageVector.Builder(
            name = "AirplaneTakeOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.52f, 4.41f)
                lineToRelative(1.87f, 1.52f)
                lineToRelative(-0.5f, 0.56f)
                curveToRelative(-0.12f, 0.15f, -0.23f, 0.2f, -0.29f, 0.21f)
                lineToRelative(-3.46f, 0.72f)
                lineToRelative(-0.38f, -0.68f)
                arcToRelative(1.84f, 1.84f, 0f, false, true, 2.76f, -2.33f)
                close()
                moveToRelative(6.17f, 0.1f)
                curveToRelative(2.24f, -0.18f, 3.91f, 1.24f, 4.86f, 2.32f)
                curveToRelative(0.49f, 0.56f, 0.58f, 1.27f, 0.37f, 1.88f)
                curveToRelative(-0.2f, 0.6f, -0.69f, 1.1f, -1.34f, 1.32f)
                lineToRelative(-5.37f, 1.85f)
                lineToRelative(-3.23f, 4.32f)
                arcToRelative(2f, 2f, 0f, false, true, -3.46f, -1.97f)
                lineToRelative(0.5f, -1.23f)
                lineToRelative(-3.3f, 0.63f)
                arcTo(2.3f, 2.3f, 0f, false, true, 3f, 11.38f)
                verticalLineTo(7.7f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, 3.18f, -0.8f)
                lineToRelative(0.96f, 1.76f)
                lineToRelative(4.67f, -0.97f)
                curveToRelative(0.3f, -0.06f, 0.61f, -0.26f, 0.85f, -0.55f)
                curveToRelative(0.38f, -0.45f, 0.93f, -1.05f, 1.6f, -1.57f)
                arcTo(4.7f, 4.7f, 0f, false, true, 16.7f, 4.5f)
                close()
                moveTo(3.75f, 19.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(3.75f)
                close()
            }
        }.build()
        return _AirplaneTakeOff24!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneTakeOff24: ImageVector? = null
