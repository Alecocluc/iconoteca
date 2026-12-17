package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GlobeOff12: ImageVector
    get() {
        if (_GlobeOff12 != null) {
            return _GlobeOff12!!
        }
        _GlobeOff12 = ImageVector.Builder(
            name = "GlobeOff12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(2.13f, 2.84f)
                lineToRelative(-0.98f, -0.99f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(9f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.99f, -0.98f)
                arcToRelative(5f, 5f, 0f, false, true, -7.04f, -7.04f)
                close()
                moveToRelative(6.32f, 6.32f)
                lineToRelative(-0.7f, -0.7f)
                curveToRelative(-0.12f, 0.5f, -0.27f, 0.94f, -0.44f, 1.32f)
                arcToRelative(4f, 4f, 0f, false, false, 1.14f, -0.62f)
                close()
                moveTo(6.9f, 7.59f)
                lineTo(5.79f, 6.5f)
                horizontalLineToRelative(-0.78f)
                curveToRelative(0.05f, 1.08f, 0.24f, 2f, 0.5f, 2.66f)
                arcToRelative(2.45f, 2.45f, 0f, false, false, 0.49f, 0.81f)
                arcToRelative(2.45f, 2.45f, 0f, false, false, 0.49f, -0.8f)
                curveToRelative(0.17f, -0.43f, 0.3f, -0.96f, 0.4f, -1.58f)
                close()
                moveTo(4.06f, 4.77f)
                lineTo(2.84f, 3.55f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, -0.8f, 1.95f)
                horizontalLineTo(4f)
                lineToRelative(0.05f, -0.73f)
                close()
                moveToRelative(0.63f, 5.01f)
                arcToRelative(8.96f, 8.96f, 0f, false, true, -0.68f, -3.28f)
                horizontalLineTo(2.03f)
                arcTo(4f, 4f, 0f, false, false, 4.7f, 9.78f)
                close()
                moveToRelative(1.8f, -6.94f)
                curveToRelative(0.2f, 0.51f, 0.37f, 1.2f, 0.45f, 1.98f)
                lineTo(8.62f, 6.5f)
                horizontalLineToRelative(1.35f)
                curveToRelative(-0.05f, 0.37f, -0.15f, 0.73f, -0.29f, 1.06f)
                lineToRelative(0.75f, 0.75f)
                arcToRelative(5f, 5f, 0f, false, false, -6.75f, -6.75f)
                lineToRelative(1.69f, 1.69f)
                curveToRelative(0.04f, -0.15f, 0.1f, -0.29f, 0.14f, -0.41f)
                arcTo(2.45f, 2.45f, 0f, false, true, 6f, 2.03f)
                lineToRelative(0.05f, 0.05f)
                curveToRelative(0.13f, 0.13f, 0.28f, 0.37f, 0.44f, 0.76f)
                close()
                moveToRelative(1.5f, 2.66f)
                arcToRelative(8.96f, 8.96f, 0f, false, false, -0.68f, -3.28f)
                arcTo(4f, 4f, 0f, false, true, 9.97f, 5.5f)
                horizontalLineTo(7.99f)
                close()
            }
        }.build()
        return _GlobeOff12!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeOff12: ImageVector? = null
