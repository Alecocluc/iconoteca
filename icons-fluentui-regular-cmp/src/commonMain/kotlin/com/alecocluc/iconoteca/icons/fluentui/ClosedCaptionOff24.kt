package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClosedCaptionOff24: ImageVector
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
                moveTo(17.44f, 18.5f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.73f, 0.44f, -1.35f, 1.07f, -1.61f)
                lineTo(7.4f, 8.46f)
                curveTo(6.3f, 9.04f, 5.5f, 10.3f, 5.5f, 12f)
                curveToRelative(0f, 3.14f, 2.72f, 4.77f, 5.12f, 3.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.74f, -1.3f)
                curveTo(8.48f, 14.9f, 7f, 14f, 7f, 12f)
                curveToRelative(0f, -1.37f, 0.69f, -2.22f, 1.57f, -2.37f)
                lineToRelative(8.87f, 8.87f)
                close()
                moveToRelative(2.99f, -1.25f)
                curveToRelative(0.05f, -0.16f, 0.07f, -0.32f, 0.07f, -0.5f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(8.68f)
                lineTo(7.18f, 4f)
                horizontalLineToRelative(11.57f)
                curveTo(20.55f, 4f, 22f, 5.46f, 22f, 7.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.6f, -0.16f, 1.15f, -0.44f, 1.63f)
                lineToRelative(-1.13f, -1.13f)
                close()
                moveToRelative(-5.88f, -5.88f)
                lineToRelative(-1.2f, -1.2f)
                arcToRelative(3.26f, 3.26f, 0f, false, true, 4.77f, -1.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, 1.3f)
                curveToRelative(-1.24f, -0.7f, -2.55f, -0.08f, -2.83f, 1.47f)
                close()
            }
        }.build()
        return _ClosedCaptionOff24!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaptionOff24: ImageVector? = null
