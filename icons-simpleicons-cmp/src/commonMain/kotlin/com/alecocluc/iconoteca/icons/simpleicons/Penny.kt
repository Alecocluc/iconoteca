package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Penny: ImageVector
    get() {
        if (_Penny != null) {
            return _Penny!!
        }
        _Penny = ImageVector.Builder(
            name = "Penny",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.053f, 11.914f)
                horizontalLineToRelative(0.368f)
                curveToRelative(0.419f, 0f, 0.675f, -0.245f, 0.718f, -0.556f)
                curveToRelative(0.043f, -0.27f, -0.154f, -0.556f, -0.547f, -0.556f)
                horizontalLineTo(2.24f)
                close()
                moveToRelative(18.611f, -0.638f)
                lineToRelative(0.839f, -1.504f)
                horizontalLineToRelative(1.924f)
                lineToRelative(-2.908f, 4.399f)
                horizontalLineTo(18.56f)
                lineToRelative(0.933f, -1.26f)
                lineToRelative(-1.07f, -3.049f)
                lineToRelative(-0.727f, 4.309f)
                horizontalLineToRelative(-1.54f)
                lineToRelative(-0.949f, -2.036f)
                lineToRelative(-0.342f, 2.036f)
                horizontalLineToRelative(-1.54f)
                lineToRelative(0.745f, -4.4f)
                horizontalLineToRelative(1.582f)
                lineToRelative(0.915f, 1.971f)
                lineToRelative(0.334f, -1.97f)
                horizontalLineToRelative(3.37f)
                lineToRelative(0.393f, 1.504f)
                close()
                moveToRelative(-7.21f, -1.504f)
                lineToRelative(-0.744f, 4.399f)
                horizontalLineToRelative(-1.54f)
                lineToRelative(-0.949f, -2.036f)
                lineToRelative(-0.342f, 2.036f)
                horizontalLineToRelative(-1.54f)
                lineToRelative(0.745f, -4.4f)
                horizontalLineToRelative(1.582f)
                lineToRelative(0.915f, 1.971f)
                lineToRelative(0.334f, -1.97f)
                horizontalLineToRelative(1.539f)
                close()
                moveTo(3.036f, 9.707f)
                curveToRelative(1.07f, 0f, 1.788f, 0.547f, 1.797f, 1.438f)
                lineToRelative(0.23f, -1.373f)
                horizontalLineToRelative(3.49f)
                lineToRelative(-0.188f, 1.112f)
                horizontalLineTo(6.517f)
                lineToRelative(-0.094f, 0.523f)
                horizontalLineToRelative(1.668f)
                lineToRelative(-0.188f, 1.104f)
                horizontalLineTo(6.235f)
                lineToRelative(-0.094f, 0.548f)
                horizontalLineToRelative(1.873f)
                lineToRelative(-0.188f, 1.112f)
                horizontalLineTo(4.32f)
                lineToRelative(0.402f, -2.38f)
                curveToRelative(-0.273f, 0.77f, -1.009f, 1.227f, -1.967f, 1.227f)
                horizontalLineToRelative(-0.88f)
                lineToRelative(-0.198f, 1.153f)
                horizontalLineTo(0f)
                lineToRelative(0.753f, -4.464f)
                close()
                moveTo(24f, 13.345f)
                curveToRelative(0f, 0.523f, -0.445f, 0.948f, -0.992f, 0.948f)
                curveToRelative(-0.547f, 0f, -0.992f, -0.425f, -0.992f, -0.948f)
                curveToRelative(0f, -0.523f, 0.445f, -0.948f, 0.992f, -0.948f)
                curveToRelative(0.556f, 0.008f, 0.992f, 0.425f, 0.992f, 0.948f)
                close()
            }
        }.build()
        return _Penny!!
    }

@Suppress("ObjectPropertyName")
private var _Penny: ImageVector? = null
