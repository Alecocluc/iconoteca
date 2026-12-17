package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClosedCaptionOff24: ImageVector
    get() {
        if (_ClosedCaptionOff24 != null) {
            return _ClosedCaptionOff24!!
        }
        _ClosedCaptionOff24 = ImageVector.Builder(
            name = "ClosedCaptionOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(1.25f, 1.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(9.5f)
                curveTo(2f, 18.55f, 3.46f, 20f, 5.25f, 20f)
                horizontalLineToRelative(13.69f)
                lineToRelative(1.78f, 1.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(5.3f, 7.41f)
                curveTo(7.68f, 9.78f, 7f, 10.63f, 7f, 12f)
                curveToRelative(0f, 2f, 1.48f, 2.9f, 2.88f, 2.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.74f, 1.3f)
                curveToRelative(-2.4f, 1.37f, -5.12f, -0.26f, -5.12f, -3.4f)
                curveToRelative(0f, -1.7f, 0.8f, -2.96f, 1.9f, -3.54f)
                lineToRelative(1.17f, 1.17f)
                close()
                moveToRelative(8.8f, 0.27f)
                curveToRelative(-1.24f, -0.7f, -2.55f, -0.08f, -2.83f, 1.47f)
                lineToRelative(7.01f, 7.01f)
                curveToRelative(0.28f, -0.48f, 0.44f, -1.03f, 0.44f, -1.63f)
                verticalLineToRelative(-9.5f)
                curveTo(22f, 5.45f, 20.54f, 4f, 18.75f, 4f)
                horizontalLineTo(7.18f)
                lineToRelative(6.18f, 6.17f)
                arcToRelative(3.26f, 3.26f, 0f, false, true, 4.76f, -1.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, 1.3f)
                close()
            }
        }.build()
        return _ClosedCaptionOff24!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaptionOff24: ImageVector? = null
