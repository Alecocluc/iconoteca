package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.CallMissedOutgoing: ImageVector
    get() {
        if (_CallMissedOutgoing != null) {
            return _CallMissedOutgoing!!
        }
        _CallMissedOutgoing = ImageVector.Builder(
            name = "CallMissedOutgoing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(3.7f, 9.11f)
                lineToRelative(7.59f, 7.59f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(6.3f, -6.3f)
                verticalLineTo(14f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(3.59f)
                lineTo(12f, 14.59f)
                lineTo(5.11f, 7.7f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                curveToRelative(-0.38f, 0.39f, -0.38f, 1.03f, 0f, 1.41f)
                close()
            }
        }.build()
        return _CallMissedOutgoing!!
    }

@Suppress("ObjectPropertyName")
private var _CallMissedOutgoing: ImageVector? = null
