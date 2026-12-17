package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DialerSip: ImageVector
    get() {
        if (_DialerSip != null) {
            return _DialerSip!!
        }
        _DialerSip = ImageVector.Builder(
            name = "DialerSip",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 8f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                reflectiveCurveToRelative(-0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(-4f, -1f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1.95f)
                curveToRelative(0.3f, 0f, 0.55f, -0.25f, 0.55f, -0.55f)
                verticalLineToRelative(-1.9f)
                curveToRelative(0f, -0.3f, -0.25f, -0.55f, -0.55f, -0.55f)
                horizontalLineTo(13f)
                verticalLineTo(4f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                reflectiveCurveToRelative(-0.22f, -0.5f, -0.5f, -0.5f)
                horizontalLineToRelative(-1.95f)
                curveToRelative(-0.3f, 0f, -0.55f, 0.25f, -0.55f, 0.55f)
                verticalLineToRelative(1.89f)
                curveToRelative(0f, 0.31f, 0.25f, 0.56f, 0.55f, 0.56f)
                horizontalLineTo(14f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1.5f)
                close()
                moveToRelative(7.95f, -4f)
                horizontalLineToRelative(-1.89f)
                curveToRelative(-0.31f, 0f, -0.56f, 0.25f, -0.56f, 0.55f)
                verticalLineTo(7.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                reflectiveCurveToRelative(0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.45f)
                curveToRelative(0.3f, 0f, 0.55f, -0.25f, 0.55f, -0.55f)
                verticalLineToRelative(-1.9f)
                curveToRelative(0f, -0.3f, -0.25f, -0.55f, -0.55f, -0.55f)
                close()
                moveTo(20f, 5f)
                horizontalLineToRelative(-1f)
                verticalLineTo(4f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(-0.79f, 10.27f)
                lineToRelative(-2.54f, -0.29f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, -1.64f, 0.57f)
                lineToRelative(-1.84f, 1.84f)
                arcTo(15.045f, 15.045f, 0f, false, true, 6.6f, 10.8f)
                lineToRelative(1.85f, -1.85f)
                curveToRelative(0.43f, -0.43f, 0.64f, -1.04f, 0.57f, -1.64f)
                lineToRelative(-0.29f, -2.52f)
                arcToRelative(2f, 2f, 0f, false, false, -1.98f, -1.78f)
                horizontalLineTo(5.02f)
                curveToRelative(-1.13f, 0f, -2.07f, 0.94f, -2f, 2.07f)
                curveToRelative(0.53f, 8.54f, 7.36f, 15.36f, 15.89f, 15.89f)
                curveToRelative(1.13f, 0.07f, 2.07f, -0.87f, 2.07f, -2f)
                verticalLineToRelative(-1.73f)
                curveToRelative(0.01f, -1f, -0.76f, -1.86f, -1.77f, -1.97f)
                close()
            }
        }.build()
        return _DialerSip!!
    }

@Suppress("ObjectPropertyName")
private var _DialerSip: ImageVector? = null
