package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.EditLocationAlt: ImageVector
    get() {
        if (_EditLocationAlt != null) {
            return _EditLocationAlt!!
        }
        _EditLocationAlt = ImageVector.Builder(
            name = "EditLocationAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.54f, 13f)
                horizontalLineTo(10f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineTo(8.46f)
                curveToRelative(0f, -0.26f, 0.11f, -0.52f, 0.29f, -0.7f)
                lineToRelative(5.32f, -5.32f)
                arcTo(8.17f, 8.17f, 0f, false, false, 12f, 2f)
                curveToRelative(-4.2f, 0f, -8f, 3.22f, -8f, 8.2f)
                curveToRelative(0f, 3.18f, 2.44f, 6.92f, 7.33f, 11.22f)
                curveToRelative(0.38f, 0.33f, 0.96f, 0.33f, 1.34f, 0f)
                curveTo(17.56f, 17.12f, 20f, 13.37f, 20f, 10.2f)
                curveToRelative(0f, -1.01f, -0.16f, -1.94f, -0.45f, -2.8f)
                lineToRelative(-5.31f, 5.31f)
                curveToRelative(-0.18f, 0.18f, -0.44f, 0.29f, -0.7f, 0.29f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 11f)
                horizontalLineToRelative(2.12f)
                lineToRelative(6.16f, -6.16f)
                lineToRelative(-2.12f, -2.12f)
                lineTo(11f, 8.88f)
                close()
                moveToRelative(9.71f, -9f)
                lineTo(20f, 1.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-0.72f, 0.72f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                close()
            }
        }.build()
        return _EditLocationAlt!!
    }

@Suppress("ObjectPropertyName")
private var _EditLocationAlt: ImageVector? = null
