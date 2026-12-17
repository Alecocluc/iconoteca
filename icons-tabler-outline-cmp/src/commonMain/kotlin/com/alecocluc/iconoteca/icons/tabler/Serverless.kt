package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Serverless: ImageVector
    get() {
        if (_Serverless != null) {
            return _Serverless!!
        }
        _Serverless = ImageVector.Builder(
            name = "Serverless",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(8f, 19f)
                lineToRelative(3.03f, 1.748f)
                arcToRelative(2f, 2f, 0f, false, false, 1.94f, 0f)
                lineToRelative(6f, -3.843f)
                arcToRelative(2f, 2f, 0f, false, false, 1.03f, -1.753f)
                verticalLineToRelative(-6.152f)
                lineToRelative(-8f, 3f)
                lineToRelative(-8f, 3f)
                verticalLineToRelative(-6.405f)
                curveToRelative(0f, -0.728f, 0.394f, -1.399f, 1.03f, -1.752f)
                lineToRelative(6f, -3.582f)
                arcToRelative(2.05f, 2.05f, 0f, false, true, 2f, 0f)
                lineToRelative(2.97f, 1.739f)
            }
        }.build()
        return _Serverless!!
    }

@Suppress("ObjectPropertyName")
private var _Serverless: ImageVector? = null
